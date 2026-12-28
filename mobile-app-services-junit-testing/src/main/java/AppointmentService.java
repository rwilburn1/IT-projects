import java.util.HashMap;
import java.util.Map;

/**
 * AppointmentService stores appointments in memory and supports
 * adding and deleting appointments by appointment ID.
 */
public class AppointmentService {

    // In-memory storage, keyed by appointment ID
    private final Map<String, Appointment> appointments = new HashMap<>();

    /** Adds an appointment. The appointment ID must be unique. */
    public void addAppointment(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment must not be null");
        }
        if (appointments.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException(
                    "Appointment ID already exists: " + appointment.getAppointmentId());
        }
        appointments.put(appointment.getAppointmentId(), appointment);
    }

    /** Deletes the appointment with the given ID. */
    public void deleteAppointment(String appointmentId) {
        if (!appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException("Appointment ID not found: " + appointmentId);
        }
        appointments.remove(appointmentId);
    }

    /** Returns the appointment with the given ID, or null if none exists. */
    public Appointment getAppointment(String appointmentId) {
        return appointments.get(appointmentId);
    }
}
