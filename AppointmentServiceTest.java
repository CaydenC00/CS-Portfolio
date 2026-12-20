import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the AppointmentService class.
 * Verifies adding, deleting, retrieving, and error handling for in-memory appointments.
 */
public class AppointmentServiceTest {
    private AppointmentService service;
    private Appointment appointment;

    /**
     * Initializes a clean AppointmentService and sample Appointment before each test case.
     */
    @BeforeEach
    public void setUp() {
        service = new AppointmentService();
        Date futureDate = new Date(System.currentTimeMillis() + 86400000L);
        appointment = new Appointment("A001", futureDate, "Project review meeting");
    }

    /**
     * Verifies that a valid appointment is added and can be retrieved by ID.
     */
    @Test
    public void testAddAppointmentSuccess() {
        service.addAppointment(appointment);
        assertEquals(appointment, service.getAppointment("A001"));
    }

    /**
     * Verifies that adding a null appointment or duplicate appointment ID throws an exception.
     */
    @Test
    public void testAddDuplicateOrNullAppointment() {
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(null));
        service.addAppointment(appointment);
        Date futureDate = new Date(System.currentTimeMillis() + 172800000L);
        Appointment duplicate = new Appointment("A001", futureDate, "Duplicate ID appointment");
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(duplicate));
    }

    /**
     * Verifies deleting an existing appointment and exception handling for missing/null IDs.
     */
    @Test
    public void testDeleteAppointment() {
        service.addAppointment(appointment);
        service.deleteAppointment("A001");
        assertThrows(IllegalArgumentException.class, () -> service.getAppointment("A001"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteAppointment("A001"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteAppointment(null));
    }
}
