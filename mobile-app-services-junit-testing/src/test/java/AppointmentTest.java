import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppointmentTest {

    private static final long ONE_DAY = 24L * 60 * 60 * 1000;

    private static final String ID = "1234567890";                  // 10 chars
    private static final String ID_11 = "12345678901";
    private static final String DESCRIPTION = "Annual checkup";
    private static final String DESCRIPTION_50 =
            "12345678901234567890123456789012345678901234567890";
    private static final String DESCRIPTION_51 =
            "123456789012345678901234567890123456789012345678901";

    private Date tomorrow;
    private Date nextWeek;
    private Date yesterday;

    @BeforeEach
    public void setUp() {
        long now = System.currentTimeMillis();
        tomorrow = new Date(now + ONE_DAY);
        nextWeek = new Date(now + 7 * ONE_DAY);
        yesterday = new Date(now - ONE_DAY);
    }

    private Appointment validAppointment() {
        return new Appointment(ID, tomorrow, DESCRIPTION);
    }

    // ---------- Valid creation ----------

    @Test
    public void testAppointmentCreatedWithValidValues() {
        Appointment appointment = validAppointment();
        assertEquals(ID, appointment.getAppointmentId());
        assertEquals(tomorrow, appointment.getAppointmentDate());
        assertEquals(DESCRIPTION, appointment.getDescription());
    }

    @Test
    public void testFieldsAtMaximumLengthAreAccepted() {
        Appointment appointment = new Appointment("ABCDEFGHIJ", tomorrow, DESCRIPTION_50);
        assertEquals("ABCDEFGHIJ", appointment.getAppointmentId());
        assertEquals(DESCRIPTION_50, appointment.getDescription());
    }

    // ---------- Appointment ID ----------

    @Test
    public void testAppointmentIdTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(ID_11, tomorrow, DESCRIPTION));
    }

    @Test
    public void testAppointmentIdNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(null, tomorrow, DESCRIPTION));
    }

    @Test
    public void testAppointmentIdFieldIsFinal() throws NoSuchFieldException {
        // A final field can never be reassigned, no matter what methods exist
        Field idField = Appointment.class.getDeclaredField("appointmentId");
        assertTrue(Modifier.isFinal(idField.getModifiers()), "appointmentId must be final");
    }

    @Test
    public void testAppointmentIdUnchangedAfterUpdates() {
        Appointment appointment = validAppointment();
        appointment.setAppointmentDate(nextWeek);
        appointment.setDescription("Dental cleaning");
        assertEquals(ID, appointment.getAppointmentId());
    }

    // ---------- Appointment date ----------

    @Test
    public void testAppointmentDateInPast() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(ID, yesterday, DESCRIPTION));
    }

    @Test
    public void testAppointmentDateNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(ID, null, DESCRIPTION));
    }

    @Test
    public void testSetAppointmentDateValid() {
        Appointment appointment = validAppointment();
        appointment.setAppointmentDate(nextWeek);
        assertEquals(nextWeek, appointment.getAppointmentDate());
        assertEquals(DESCRIPTION, appointment.getDescription()); // other field unchanged
    }

    @Test
    public void testSetAppointmentDateNullRejected() {
        Appointment appointment = validAppointment();
        assertThrows(IllegalArgumentException.class, () -> appointment.setAppointmentDate(null));
        assertEquals(tomorrow, appointment.getAppointmentDate());
    }

    @Test
    public void testSetAppointmentDateInPastRejected() {
        Appointment appointment = validAppointment();
        assertThrows(IllegalArgumentException.class,
                () -> appointment.setAppointmentDate(yesterday));
        assertEquals(tomorrow, appointment.getAppointmentDate());
    }

    @Test
    public void testChangingOriginalDateDoesNotChangeAppointment() {
        // Date objects can be changed, so the appointment must keep its own copy
        Date original = new Date(tomorrow.getTime());
        Appointment appointment = new Appointment(ID, original, DESCRIPTION);
        original.setTime(yesterday.getTime());
        assertEquals(tomorrow, appointment.getAppointmentDate());
    }

    @Test
    public void testChangingReturnedDateDoesNotChangeAppointment() {
        Appointment appointment = validAppointment();
        Date returned = appointment.getAppointmentDate();
        returned.setTime(yesterday.getTime());
        assertNotSame(returned, appointment.getAppointmentDate());
        assertEquals(tomorrow, appointment.getAppointmentDate());
    }

    // ---------- Description ----------

    @Test
    public void testDescriptionTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(ID, tomorrow, DESCRIPTION_51));
    }

    @Test
    public void testDescriptionNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Appointment(ID, tomorrow, null));
    }

    @Test
    public void testSetDescriptionValid() {
        Appointment appointment = validAppointment();
        appointment.setDescription("Dental cleaning");
        assertEquals("Dental cleaning", appointment.getDescription());
        assertEquals(tomorrow, appointment.getAppointmentDate()); // other field unchanged
    }

    @Test
    public void testSetDescriptionNullRejected() {
        Appointment appointment = validAppointment();
        assertThrows(IllegalArgumentException.class, () -> appointment.setDescription(null));
        assertEquals(DESCRIPTION, appointment.getDescription());
    }

    @Test
    public void testSetDescriptionTooLongRejected() {
        Appointment appointment = validAppointment();
        assertThrows(IllegalArgumentException.class,
                () -> appointment.setDescription(DESCRIPTION_51));
        assertEquals(DESCRIPTION, appointment.getDescription());
    }
}
