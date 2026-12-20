import java.util.Date;

/**
 * Represents an appointment entity in the mobile application.
 * Enforces validation constraints on appointment ID, appointment date, and description.
 */
public class Appointment {
    private final String appointmentId;
    private Date appointmentDate;
    private String description;

    /**
     * Constructs a new Appointment instance with validated fields.
     *
     * @param appointmentId   Unique identifier for the appointment (max 10 characters, non-null, non-updatable).
     * @param appointmentDate Scheduled date of the appointment (non-null, cannot be in the past).
     * @param description     Description of the appointment (max 50 characters, non-null).
     * @throws IllegalArgumentException if any parameter violates length, date, or null constraints.
     */
    public Appointment(String appointmentId, Date appointmentDate, String description) {
        if (appointmentId == null || appointmentId.length() > 10) {
            throw new IllegalArgumentException("Appointment ID must not be null and cannot exceed 10 characters.");
        }
        this.appointmentId = appointmentId;
        setAppointmentDate(appointmentDate);
        setDescription(description);
    }

    /**
     * Retrieves the unique appointment ID.
     *
     * @return The immutable appointment ID string.
     */
    public String getAppointmentId() {
        return appointmentId;
    }

    /**
     * Retrieves a defensive copy of the scheduled appointment date.
     *
     * @return A Date object representing the appointment date.
     */
    public Date getAppointmentDate() {
        return new Date(appointmentDate.getTime());
    }

    /**
     * Updates the scheduled appointment date after verifying it is not null or in the past.
     *
     * @param appointmentDate The new appointment Date (non-null, not before the current date/time).
     * @throws IllegalArgumentException if appointmentDate is null or in the past.
     */
    public void setAppointmentDate(Date appointmentDate) {
        if (appointmentDate == null || appointmentDate.before(new Date())) {
            throw new IllegalArgumentException("Appointment date must not be null and cannot be in the past.");
        }
        this.appointmentDate = new Date(appointmentDate.getTime());
    }

    /**
     * Retrieves the appointment description.
     *
     * @return The description string.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Updates the appointment description after validating length and null constraints.
     *
     * @param description The new description (max 50 characters, non-null).
     * @throws IllegalArgumentException if description is null or longer than 50 characters.
     */
    public void setDescription(String description) {
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Appointment description must not be null and cannot exceed 50 characters.");
        }
        this.description = description;
    }
}
