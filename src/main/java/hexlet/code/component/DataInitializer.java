package hexlet.code.component;

import hexlet.code.dto.TaskStatusCreateDTO;
import hexlet.code.dto.UserCreateDTO;
import hexlet.code.repository.TaskStatusRepository;
import hexlet.code.repository.UserRepository;
import hexlet.code.service.TaskStatusService;
import hexlet.code.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Map;
import hexlet.code.dto.LabelCreateDTO;
import hexlet.code.repository.LabelRepository;
import hexlet.code.service.LabelService;
import java.util.List;


@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final UserService userService;
    private final TaskStatusRepository taskStatusRepository;
    private final TaskStatusService taskStatusService;
    private final LabelRepository labelRepository;
    private final LabelService labelService;

    @Override
    public void run(ApplicationArguments args) {
        var email = "hexlet@example.com";
        if (userRepository.findByEmail(email).isEmpty()) {
            var userData = new UserCreateDTO();
            userData.setEmail(email);
            userData.setPassword("qwerty");
            userService.create(userData);
        }

        var defaultStatuses = Map.of(
                "draft", "Draft",
                "to_review", "ToReview",
                "to_be_fixed", "ToBeFixed",
                "to_publish", "ToPublish",
                "published", "Published"
        );

        defaultStatuses.forEach((slug, name) -> {
            if (taskStatusRepository.findBySlug(slug).isEmpty()) {
                var statusData = new TaskStatusCreateDTO();
                statusData.setSlug(slug);
                statusData.setName(name);
                taskStatusService.create(statusData);
            }
        });

        var defaultLabels = List.of("feature", "bug");
        defaultLabels.forEach(name -> {
            if (labelRepository.findByName(name).isEmpty()) {
                var labelData = new LabelCreateDTO();
                labelData.setName(name);
                labelService.create(labelData);
            }
        });

    }
}
