/**
 * Task represents a single task in the mobile application.
 *
 * Requirements:
 *  - taskId:      required, unique, max 10 characters, not null, not updatable
 *  - name:        required, max 20 characters, not null
 *  - description: required, max 50 characters, not null
 */
public class Task {

    private static final int MAX_ID_LENGTH = 10;
    private static final int MAX_NAME_LENGTH = 20;
    private static final int MAX_DESCRIPTION_LENGTH = 50;

    // final with no setter, so the ID cannot be changed after creation
    private final String taskId;
    private String name;
    private String description;

    public Task(String taskId, String name, String description) {
        validateLength(taskId, "Task ID", MAX_ID_LENGTH);
        this.taskId = taskId;
        setName(name);
        setDescription(description);
    }

    public String getTaskId() {
        return taskId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        validateLength(name, "Name", MAX_NAME_LENGTH);
        this.name = name;
    }

    public void setDescription(String description) {
        validateLength(description, "Description", MAX_DESCRIPTION_LENGTH);
        this.description = description;
    }

    // Throws if the value is null or longer than the maximum length
    private static void validateLength(String value, String fieldName, int maxLength) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " must not be null");
        }
        if (value.length() > maxLength) {
            throw new IllegalArgumentException(
                    fieldName + " must be no longer than " + maxLength + " characters");
        }
    }
}
