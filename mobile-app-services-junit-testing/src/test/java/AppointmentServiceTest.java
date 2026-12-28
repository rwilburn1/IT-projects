import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppointmentServiceTest {

    private static final long ONE_DAY = 24L * 60 * 60 * 1000;

    private static final String ID = "1";
    private static final String DESCRIPTION = "Annual checkup";
    private static final String MISSING_ID = "999";

    private AppointmentService service;
    private Date tomorrow;

    @BeforeEach
    public void setUp() {
        // Start each test with a fresh service holding one appointment
        tomorrow = new Date(System.currentTimeMillis() + ONE_DAY);
        service = new AppointmentService();
        service.addAppointment(new Appointment(ID, tomorrow, DESCRIPTION));
    }

    // ---------- Add ----------

    @Test
    public void testAddAppointment() {
        Date nextWeek = new Date(System.currentTimeMillis() + 7 * ONE_DAY);
        service.addAppointment(new Appointment("2", nextWeek, "Dental cleaning"));
        Appointment added = service.getAppointment("2");
        assertNotNull(added);
        assertEquals(nextWeek, added.getAppointmentDate());
        assertEquals("Dental cleaning", added.getDescription());
    }

    @Test
    public void testAddAppointmentWithDuplicateIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(
                new Appointment(ID, tomorrow, "Dental cleaning")));
        // Original appointment is unchanged
        assertEquals(DESCRIPTION, service.getAppointment(ID).getDescription());
    }

    @Test
    public void testAddNullAppointmentFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(null));
    }

    // ---------- Get ----------

    @Test
    public void testGetAppointmentUnknownIdReturnsNull() {
        assertNull(service.getAppointment(MISSING_ID));
    }

    // ---------- Delete ----------

    @Test
    public void testDeleteAppointment() {
        service.deleteAppointment(ID);
        assertNull(service.getAppointment(ID));
    }

    @Test
    public void testDeleteNonexistentAppointmentFails() {
        assertThrows(IllegalArgumentException.class,
                () -> service.deleteAppointment(MISSING_ID));
        assertNotNull(service.getAppointment(ID)); // existing appointment not affected
    }

    @Test
    public void testDeleteOnlyRemovesMatchingAppointment() {
        service.addAppointment(new Appointment("2", tomorrow, "Dental cleaning"));
        service.deleteAppointment(ID);
        assertNull(service.getAppointment(ID));
        assertNotNull(service.getAppointment("2"));
    }

    @Test
    public void testDeletedIdCanBeReused() {
        service.deleteAppointment(ID);
        service.addAppointment(new Appointment(ID, tomorrow, "Dental cleaning"));
        assertEquals("Dental cleaning", service.getAppointment(ID).getDescription());
    }
}
