import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Task class.
 * Verifies valid object creation, setter updates, and boundary/null validation rules.
 */
public class TaskTest {

    /**
     * Verifies that a Task with valid field lengths initializes properly.
     */
    @Test
    public void testValidTaskCreation() {
        Task task = new Task("1234567890", "Complete Milestone", "Finish coding and testing the Task Service");
        assertEquals("1234567890", task.getTaskId());
        assertEquals("Complete Milestone", task.getName());
        assertEquals("Finish coding and testing the Task Service", task.getDescription());
    }

    /**
     * Verifies that null or overly long (>10 chars) task IDs throw an exception.
     */
    @Test
    public void testTaskIdValidation() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Task(null, "Valid Name", "Valid Description");
        });
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345678901", "Valid Name", "Valid Description");
        });
    }

    /**
     * Verifies that null or overly long (>20 chars) task names throw an exception,
     * and that valid updates up to 20 characters succeed.
     */
    @Test
    public void testNameValidation() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", null, "Valid Description");
        });
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "123456789012345678901", "Valid Description");
        });
        Task task = new Task("123", "Initial Name", "Valid Description");
        task.setName("12345678901234567890");
        assertEquals("12345678901234567890", task.getName());
    }

    /**
     * Verifies that null or overly long (>50 chars) task descriptions throw an exception,
     * and that valid updates up to 50 characters succeed.
     */
    @Test
    public void testDescriptionValidation() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "Valid Name", null);
        });
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "Valid Name", "123456789012345678901234567890123456789012345678901");
        });
        Task task = new Task("123", "Valid Name", "Initial Description");
        task.setDescription("12345678901234567890123456789012345678901234567890");
        assertEquals("12345678901234567890123456789012345678901234567890", task.getDescription());
    }
}
