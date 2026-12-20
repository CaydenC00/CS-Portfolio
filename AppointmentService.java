import java.util.HashMap;
import java.util.Map;

/**
 * Manages appointments in memory and provides operations
 * to add, delete, and retrieve appointments by unique ID.
 */
public class AppointmentService {
    private final Map<String, Appointment> appointments = new HashMap<>();

    /**
     * Adds a new appointment to the collection if its ID is unique.
     *
     * @param appointment The Appointment object to add.
     * @throws IllegalArgumentException if the appointment is null or its ID already exists.
     */
    public void addAppointment(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null.");
        }
        if (appointments.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException("Appointment ID already exists.");
        }
        appointments.put(appointment.getAppointmentId(), appointment);
    }

    /**
     * Deletes an existing appointment matching the specified appointment ID.
     *
     * @param appointmentId The unique ID of the appointment to remove.
     * @throws IllegalArgumentException if appointmentId is null or no matching appointment exists.
     */
    public void deleteAppointment(String appointmentId) {
        if (appointmentId == null || !appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException("Appointment ID does not exist.");
        }
        appointments.remove(appointmentId);
    }

    /**
     * Retrieves an appointment by its unique ID.
     *
     * @param appointmentId The unique appointment ID to look up.
     * @return The matching Appointment object.
     * @throws IllegalArgumentException if appointmentId is null or no matching appointment exists.
     */
    public Appointment getAppointment(String appointmentId) {
        if (appointmentId == null || !appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException("Appointment ID does not exist.");
        }
        return appointments.get(appointmentId);
    }
}
