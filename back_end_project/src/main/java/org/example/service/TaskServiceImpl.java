package org.example.service;

import org.example.dto.TaskRequestDTO;
import org.example.dto.TaskResponseDTO;
import org.example.model.Task;
import org.example.model.User;
import org.example.repository.TaskRepository;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    private Task.Status parseStatus(String status) {
        if (status == null) {
            return null;
        }
        try {
            return Task.Status.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new RuntimeException("Invalid status value. Allowed: TODO, IN_PROGRESS, COMPLETED");
        }
    }

    @Override
    public TaskResponseDTO createTask(TaskRequestDTO request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        task.setStatus(parseStatus(request.getStatus()));
        task.setUser(user);

        Task saved = taskRepository.save(task);

        return new TaskResponseDTO(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription(),
                saved.getDueDate(),
                saved.getStatus() != null ? saved.getStatus().name() : null
        );
    }

    @Override
    public List<TaskResponseDTO> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        List<TaskResponseDTO> responseList = new ArrayList<>();
        for (Task task : tasks) {
            responseList.add(new TaskResponseDTO(
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.getDueDate(),
                    task.getStatus() != null ? task.getStatus().name() : null
            ));
        }
        return responseList;
    }

    @Override
    public TaskResponseDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getStatus() != null ? task.getStatus().name() : null
        );
    }

    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        task.setStatus(parseStatus(request.getStatus()));

        Task updated = taskRepository.save(task);

        return new TaskResponseDTO(
                updated.getId(),
                updated.getTitle(),
                updated.getDescription(),
                updated.getDueDate(),
                updated.getStatus() != null ? updated.getStatus().name() : null
        );
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public List<TaskResponseDTO> getTasksByStatus(String status) {
        Task.Status enumStatus = parseStatus(status);
        List<Task> tasks = taskRepository.findByStatus(enumStatus);
        List<TaskResponseDTO> responseList = new ArrayList<>();
        for (Task task : tasks) {
            responseList.add(new TaskResponseDTO(
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.getDueDate(),
                    task.getStatus() != null ? task.getStatus().name() : null
            ));
        }
        return responseList;
    }
}
