import java.util.HashMap;
import java.util.Map;

/**
 * TaskService stores tasks in memory and supports adding,
 * deleting, and updating tasks by task ID.
 */
public class TaskService {

    // In-memory storage, keyed by task ID
    private final Map<String, Task> tasks = new HashMap<>();

    /** Adds a task. The task ID must be unique. */
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException(
                    "Task ID already exists: " + task.getTaskId());
        }
        tasks.put(task.getTaskId(), task);
    }

    /** Deletes the task with the given ID. */
    public void deleteTask(String taskId) {
        findTask(taskId);
        tasks.remove(taskId);
    }

    public void updateName(String taskId, String name) {
        findTask(taskId).setName(name);
    }

    public void updateDescription(String taskId, String description) {
        findTask(taskId).setDescription(description);
    }

    /** Returns the task with the given ID, or null if none exists. */
    public Task getTask(String taskId) {
        return tasks.get(taskId);
    }

    // Returns the task or throws if the ID is not found
    private Task findTask(String taskId) {
        Task task = tasks.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found: " + taskId);
        }
        return task;
    }
}
