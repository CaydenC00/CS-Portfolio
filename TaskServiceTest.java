import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the TaskService class.
 * Verifies adding, deleting, retrieving, updating, and error handling for in-memory tasks.
 */
public class TaskServiceTest {
    private TaskService service;

    /**
     * Initializes a clean TaskService instance before each test case.
     */
    @BeforeEach
    public void setUp() {
        service = new TaskService();
    }

    /**
     * Verifies that a valid task is added and can be retrieved by its unique ID.
     */
    @Test
    public void testAddTaskSuccess() {
        Task task = new Task("001", "Write Tests", "Write JUnit 5 tests for TaskService");
        service.addTask(task);
        assertEquals(task, service.getTask("001"));
    }

    /**
     * Verifies that adding a task with a duplicate ID throws an IllegalArgumentException.
     */
    @Test
    public void testAddDuplicateTaskThrowsException() {
        Task task1 = new Task("001", "Write Tests", "First task");
        Task task2 = new Task("001", "Other Task", "Duplicate ID task");
        service.addTask(task1);

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.addTask(task2);
        });
    }

    /**
     * Verifies that adding a null task throws an IllegalArgumentException.
     */
    @Test
    public void testAddNullTaskThrowsException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.addTask(null);
        });
    }

    /**
     * Verifies that deleting an existing task removes it from the service.
     */
    @Test
    public void testDeleteTaskSuccess() {
        Task task = new Task("001", "Write Tests", "First task");
        service.addTask(task);
        service.deleteTask("001");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.getTask("001");
        });
    }

    /**
     * Verifies that deleting a non-existent or null task ID throws an IllegalArgumentException.
     */
    @Test
    public void testDeleteInvalidTaskThrowsException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.deleteTask("999");
        });
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.deleteTask(null);
        });
    }

    /**
     * Verifies that updating an existing task's name and description succeeds.
     */
    @Test
    public void testUpdateTaskFieldsSuccess() {
        Task task = new Task("001", "Old Name", "Old Description");
        service.addTask(task);

        service.updateName("001", "New Name");
        service.updateDescription("001", "New Description");

        Task updated = service.getTask("001");
        assertEquals("New Name", updated.getName());
        assertEquals("New Description", updated.getDescription());
    }

    /**
     * Verifies that updating or retrieving a non-existent or null task ID throws an IllegalArgumentException.
     */
    @Test
    public void testUpdateInvalidTaskThrowsException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.updateName("999", "New Name");
        });
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.updateDescription("999", "New Description");
        });
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            service.getTask(null);
        });
    }
}
