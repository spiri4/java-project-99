package hexlet.code.exception;

public class TaskForbiddenException extends RuntimeException {

    public static final String MESSAGE =
            "Editing or deleting this task is only allowed for the assignee";

    public TaskForbiddenException() {
        super(MESSAGE);
    }
}
