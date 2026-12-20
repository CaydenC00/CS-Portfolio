import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Appointment class.
 * Verifies valid object creation as well as ID, date, and description validation rules.
 */
public class AppointmentTest {

    /**
     * Helper method that creates a Date set 24 hours in the future.
     *
     * @return A future Date instance.
     */
    private Date getFutureDate() {
        return new Date(System.currentTimeMillis() + 86400000L);
    }

    /**
     * Helper method that creates a Date set 24 hours in the past.
     *
     * @return A past Date instance.
     */
    private Date getPastDate() {
        return new Date(System.currentTimeMillis() - 86400000L);
    }

    /**
     * Verifies that an Appointment with valid ID, future date, and description initializes properly.
     */
    @Test
    public void testValidAppointmentCreation() {
        Date futureDate = getFutureDate();
        Appointment appt = new Appointment("A123456789", futureDate, "Annual dental checkup");
        assertEquals("A123456789", appt.getAppointmentId());
        assertEquals(futureDate, appt.getAppointmentDate());
        assertEquals("Annual dental checkup", appt.getDescription());
    }

    /**
     * Verifies that null or overly long (>10 chars) appointment IDs throw an exception.
     */
    @Test
    public void testInvalidAppointmentId() {
        Date futureDate = getFutureDate();
        assertThrows(IllegalArgumentException.class, () -> 
            new Appointment(null, futureDate, "Valid description"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Appointment("12345678901", futureDate, "Valid description"));
    }

    /**
     * Verifies that null or past appointment dates throw an exception.
     */
    @Test
    public void testInvalidAppointmentDate() {
        Date pastDate = getPastDate();
        assertThrows(IllegalArgumentException.class, () -> 
            new Appointment("A001", null, "Valid description"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Appointment("A001", pastDate, "Valid description"));
    }

    /**
     * Verifies that null or overly long (>50 chars) descriptions throw an exception.
     */
    @Test
    public void testInvalidDescription() {
        Date futureDate = getFutureDate();
        assertThrows(IllegalArgumentException.class, () -> 
            new Appointment("A001", futureDate, null));
        assertThrows(IllegalArgumentException.class, () -> 
            new Appointment("A001", futureDate, "This appointment description exceeds the fifty character limit."));
    }
}
