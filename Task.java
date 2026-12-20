/**
 * Represents a task entity in the mobile application.
 * Enforces validation constraints on task ID, name, and description.
 */
public class Task {
    private final String taskId;
    private String name;
    private String description;

    /**
     * Constructs a new Task instance with validated fields.
     *
     * @param taskId      Unique identifier for the task (max 10 characters, non-null, non-updatable).
     * @param name        Task name (max 20 characters, non-null).
     * @param description Task description (max 50 characters, non-null).
     * @throws IllegalArgumentException if any parameter violates length or null constraints.
     */
    public Task(String taskId, String name, String description) {
        if (taskId == null || taskId.length() > 10) {
            throw new IllegalArgumentException("Invalid Task ID");
        }
        this.taskId = taskId;

        setName(name);
        setDescription(description);
    }

    /**
     * Retrieves the unique task ID.
     *
     * @return The immutable task ID string.
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * Retrieves the task name.
     *
     * @return The task name string.
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the task name after validating length and null constraints.
     *
     * @param name The new task name (max 20 characters, non-null).
     * @throws IllegalArgumentException if name is null or longer than 20 characters.
     */
    public void setName(String name) {
        if (name == null || name.length() > 20) {
            throw new IllegalArgumentException("Invalid Task Name");
        }
        this.name = name;
    }

    /**
     * Retrieves the task description.
     *
     * @return The task description string.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Updates the task description after validating length and null constraints.
     *
     * @param description The new task description (max 50 characters, non-null).
     * @throws IllegalArgumentException if description is null or longer than 50 characters.
     */
    public void setDescription(String description) {
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Invalid Task Description");
        }
        this.description = description;
    }
}

