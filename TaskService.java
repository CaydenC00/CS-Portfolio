import java.util.HashMap;
import java.util.Map;

/**
 * Service class for managing Task objects in memory.
 * Supports adding, deleting, retrieving, and updating tasks by unique task ID.
 */
public class TaskService {
    private final Map<String, Task> tasks = new HashMap<>();

    /**
     * Adds a new task to the in-memory store if its ID is unique.
     *
     * @param task The Task object to add.
     * @throws IllegalArgumentException if the task is null or the task ID already exists.
     */
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("Task ID already exists");
        }
        tasks.put(task.getTaskId(), task);
    }

    /**
     * Deletes an existing task matching the specified task ID.
     *
     * @param taskId The unique ID of the task to remove.
     * @throws IllegalArgumentException if taskId is null or not found.
     */
    public void deleteTask(String taskId) {
        if (taskId == null || !tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("Task ID not found");
        }
        tasks.remove(taskId);
    }

    /**
     * Updates the name of an existing task.
     *
     * @param taskId The unique ID of the task to update.
     * @param name   The new task name to assign.
     * @throws IllegalArgumentException if the task ID does not exist or name is invalid.
     */
    public void updateName(String taskId, String name) {
        getTask(taskId).setName(name);
    }

    /**
     * Updates the description of an existing task.
     *
     * @param taskId      The unique ID of the task to update.
     * @param description The new task description to assign.
     * @throws IllegalArgumentException if the task ID does not exist or description is invalid.
     */
    public void updateDescription(String taskId, String description) {
        getTask(taskId).setDescription(description);
    }

    /**
     * Retrieves a task by its unique task ID.
     *
     * @param taskId The unique ID of the task to look up.
     * @return The matching Task instance.
     * @throws IllegalArgumentException if taskId is null or no matching task is found.
     */
    public Task getTask(String taskId) {
        if (taskId == null || !tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("Task ID not found");
        }
        return tasks.get(taskId);
    }
}
