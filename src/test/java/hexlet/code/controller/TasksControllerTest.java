package hexlet.code.controller;

import hexlet.code.exception.TaskForbiddenException;
import hexlet.code.model.Label;
import hexlet.code.model.Task;
import hexlet.code.model.TaskStatus;
import hexlet.code.model.User;
import hexlet.code.repository.LabelRepository;
import hexlet.code.repository.TaskRepository;
import hexlet.code.repository.TaskStatusRepository;
import hexlet.code.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.JwtRequestPostProcessor;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TasksControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskStatusRepository taskStatusRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LabelRepository labelRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private Task testTask;
    private TaskStatus testStatus;
    private User testUser;
    private Label testLabel;
    private JwtRequestPostProcessor token;

    @BeforeEach
    void setUp() {
        taskRepository.deleteAll();
        labelRepository.deleteAll();
        taskStatusRepository.deleteAll();
        userRepository.deleteAll();

        testUser = new User();
        testUser.setFirstName("John");
        testUser.setLastName("Doe");
        testUser.setEmail("john@example.com");
        testUser.setPassword(passwordEncoder.encode("secret"));
        userRepository.save(testUser);

        testStatus = new TaskStatus();
        testStatus.setName("Draft");
        testStatus.setSlug("draft");
        taskStatusRepository.save(testStatus);

        testLabel = new Label();
        testLabel.setName("bug");
        labelRepository.save(testLabel);

        testTask = new Task();
        testTask.setName("Test Task");
        testTask.setIndex(10);
        testTask.setDescription("Task description");
        testTask.setTaskStatus(testStatus);
        testTask.setAssignee(testUser);
        testTask.setLabels(Set.of(testLabel));
        taskRepository.save(testTask);

        token = jwt().jwt(builder -> builder.subject(testUser.getEmail()));
    }

    @Test
    void testIndex() throws Exception {
        mockMvc.perform(get("/api/tasks").with(token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Test Task"))
                .andExpect(jsonPath("$[0].status").value("draft"))
                .andExpect(jsonPath("$[0].assignee_id").value(testUser.getId()));

    }

    @Test
    void testIndexWithoutAuth() throws Exception {
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testShow() throws Exception {
        mockMvc.perform(get("/api/tasks/" + testTask.getId()).with(token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Test Task"))
                .andExpect(jsonPath("$.content").value("Task description"))
                .andExpect(jsonPath("$.status").value("draft"))
                .andExpect(jsonPath("$.taskLabelIds[0]").value(testLabel.getId()));

    }

    @Test
    void testCreate() throws Exception {
        var data = new HashMap<String, Object>();
        data.put("title", "New Task");
        data.put("content", "New content");
        data.put("index", 20);
        data.put("status", "draft");
        data.put("assignee_id", testUser.getId());
        data.put("taskLabelIds", Set.of(testLabel.getId()));

        mockMvc.perform(post("/api/tasks")
                        .with(token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("New Task"))
                .andExpect(jsonPath("$.content").value("New content"))
                .andExpect(jsonPath("$.status").value("draft"))
                .andExpect(jsonPath("$.assignee_id").value(testUser.getId()))
                .andExpect(jsonPath("$.taskLabelIds[0]").value(testLabel.getId()));
    }

    @Test
    void testCreateInvalid() throws Exception {
        var data = new HashMap<String, Object>();
        data.put("title", "");
        data.put("status", "draft");

        mockMvc.perform(post("/api/tasks")
                        .with(token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testUpdateForbidden() throws Exception {
        var otherUser = new User();
        otherUser.setFirstName("Other");
        otherUser.setLastName("User");
        otherUser.setEmail("other@example.com");
        otherUser.setPassword(passwordEncoder.encode("secret"));
        userRepository.save(otherUser);

        var otherToken = jwt().jwt(builder -> builder.subject(otherUser.getEmail()));
        var data = new HashMap<String, Object>();
        data.put("title", "Hacked");

        mockMvc.perform(put("/api/tasks/" + testTask.getId())
                        .with(otherToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(TaskForbiddenException.MESSAGE));
    }

    @Test
    void testUpdateUnassignedTaskCanSetAssignee() throws Exception {
        var unassigned = new Task();
        unassigned.setName("No assignee");
        unassigned.setTaskStatus(testStatus);
        taskRepository.save(unassigned);

        var data = new HashMap<String, Object>();
        data.put("assignee_id", testUser.getId());

        mockMvc.perform(put("/api/tasks/" + unassigned.getId())
                        .with(token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.assignee_id").value(testUser.getId()));
    }

    @Test
    void testPartialUpdate() throws Exception {
        var secondLabel = new Label();
        secondLabel.setName("urgent");
        labelRepository.save(secondLabel);

        var data = new HashMap<String, Object>();
        data.put("title", "Updated Task Title");
        data.put("taskLabelIds", Set.of(secondLabel.getId()));

        mockMvc.perform(put("/api/tasks/" + testTask.getId())
                        .with(token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(data)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Task Title"))
                .andExpect(jsonPath("$.content").value("Task description"))
                .andExpect(jsonPath("$.status").value("draft"))
                .andExpect(jsonPath("$.taskLabelIds[0]").value(secondLabel.getId()));

    }

    @Test
    void testDeleteForbidden() throws Exception {
        var otherUser = new User();
        otherUser.setFirstName("Other");
        otherUser.setLastName("User");
        otherUser.setEmail("other@example.com");
        otherUser.setPassword(passwordEncoder.encode("secret"));
        userRepository.save(otherUser);

        var otherToken = jwt().jwt(builder -> builder.subject(otherUser.getEmail()));

        mockMvc.perform(delete("/api/tasks/" + testTask.getId()).with(otherToken))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(TaskForbiddenException.MESSAGE));

        assertThat(taskRepository.findById(testTask.getId())).isPresent();
    }

    @Test
    void testDelete() throws Exception {
        mockMvc.perform(delete("/api/tasks/" + testTask.getId()).with(token))
                .andExpect(status().isNoContent());

        assertThat(taskRepository.findById(testTask.getId())).isEmpty();
    }

    @Test
    void testCannotDeleteStatusWithTask() {
        assertThrows(DataIntegrityViolationException.class, () -> {
            taskStatusRepository.deleteById(testStatus.getId());
        });
    }

    @Test
    void testCannotDeleteUserWithTask() {
        assertThrows(DataIntegrityViolationException.class, () -> {
            userRepository.deleteById(testUser.getId());
        });
    }
    @Test
    void testIndexWithFilters() throws Exception {
        var anotherStatus = new TaskStatus();
        anotherStatus.setName("Published");
        anotherStatus.setSlug("published");
        taskStatusRepository.save(anotherStatus);

        var anotherTask = new Task();
        anotherTask.setName("Fix login bug");
        anotherTask.setTaskStatus(anotherStatus);
        taskRepository.save(anotherTask);

        var url = "/api/tasks?titleCont=test&assigneeId=" + testUser.getId()
                + "&status=draft&labelId=" + testLabel.getId();

        mockMvc.perform(get(url).with(token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Test Task"));
    }

}
