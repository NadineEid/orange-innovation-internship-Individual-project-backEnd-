package org.example.service;

import org.example.dto.TaskRequestDTO;
import org.example.dto.TaskResponseDTO;
import java.util.List;

public interface TaskService {

    TaskResponseDTO createTask(TaskRequestDTO request, String username);

    List<TaskResponseDTO> getAllTasks();

    TaskResponseDTO getTaskById(Long id);

    TaskResponseDTO updateTask(Long id, TaskRequestDTO request);

    void deleteTask(Long id);

    List<TaskResponseDTO> getTasksByStatus(String status);
}
