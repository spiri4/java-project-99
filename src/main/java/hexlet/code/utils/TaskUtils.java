package hexlet.code.util;

import hexlet.code.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TaskUtils {

    private final TaskRepository taskRepository;
    private final UserUtils userUtils;

    public boolean canModifyTask(Long taskId) {
        var currentUser = userUtils.getCurrentUser();
        if (currentUser == null) {
            return false;
        }
        return taskRepository.findById(taskId)
                .map(task -> task.getAssignee() == null
                        || currentUser.getId().equals(task.getAssignee().getId()))
                .orElse(false);
    }
}
