package hexlet.code.service;

import hexlet.code.dto.TaskStatusCreateDTO;
import hexlet.code.dto.TaskStatusDTO;
import hexlet.code.dto.TaskStatusUpdateDTO;

import java.util.List;

public interface TaskStatusService {

    List<TaskStatusDTO> getAll();

    TaskStatusDTO findById(Long id);

    TaskStatusDTO create(TaskStatusCreateDTO statusData);

    TaskStatusDTO update(TaskStatusUpdateDTO statusData, Long id);

    void delete(Long id);
}
