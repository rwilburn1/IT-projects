import java.util.Date;

/**
 * Appointment represents a single appointment in the mobile application.
 *
 * Requirements:
 *  - appointmentId:   required, unique, max 10 characters, not null, not updatable
 *  - appointmentDate: required, not null, cannot be in the past (java.util.Date)
 *  - description:     required, max 50 characters, not null
 */
public class Appointment {

    private static final int MAX_ID_LENGTH = 10;
    private static final int MAX_DESCRIPTION_LENGTH = 50;

    // final with no setter, so the ID cannot be changed after creation
    private final String appointmentId;
    private Date appointmentDate;
    private String description;

    public Appointment(String appointmentId, Date appointmentDate, String description) {
        if (appointmentId == null) {
            throw new IllegalArgumentException("Appointment ID must not be null");
        }
        if (appointmentId.length() > MAX_ID_LENGTH) {
            throw new IllegalArgumentException(
                    "Appointment ID must be no longer than " + MAX_ID_LENGTH + " characters");
        }
        this.appointmentId = appointmentId;
        setAppointmentDate(appointmentDate);
        setDescription(description);
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    /** Returns a copy so callers cannot change the stored date. */
    public Date getAppointmentDate() {
        return new Date(appointmentDate.getTime());
    }

    public String getDescription() {
        return description;
    }

    public void setAppointmentDate(Date appointmentDate) {
        if (appointmentDate == null) {
            throw new IllegalArgumentException("Appointment date must not be null");
        }
        if (appointmentDate.before(new Date())) {
            throw new IllegalArgumentException("Appointment date cannot be in the past");
        }
        // Store a copy, since Date objects can be changed after they are passed in
        this.appointmentDate = new Date(appointmentDate.getTime());
    }

    public void setDescription(String description) {
        if (description == null) {
            throw new IllegalArgumentException("Description must not be null");
        }
        if (description.length() > MAX_DESCRIPTION_LENGTH) {
            throw new IllegalArgumentException(
                    "Description must be no longer than " + MAX_DESCRIPTION_LENGTH + " characters");
        }
        this.description = description;
    }
}
