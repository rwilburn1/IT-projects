import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

public class TaskTest {

    private static final String ID = "1234567890";                  // 10 chars
    private static final String NAME = "Call customer";
    private static final String DESCRIPTION = "Follow up about the order";

    private static final String NAME_20 = "12345678901234567890";
    private static final String NAME_21 = "123456789012345678901";
    private static final String DESCRIPTION_50 =
            "12345678901234567890123456789012345678901234567890";
    private static final String DESCRIPTION_51 =
            "123456789012345678901234567890123456789012345678901";

    private Task validTask() {
        return new Task(ID, NAME, DESCRIPTION);
    }

    // ---------- Valid creation ----------

    @Test
    public void testTaskCreatedWithValidValues() {
        Task task = validTask();
        assertEquals(ID, task.getTaskId());
        assertEquals(NAME, task.getName());
        assertEquals(DESCRIPTION, task.getDescription());
    }

    @Test
    public void testFieldsAtMaximumLengthAreAccepted() {
        Task task = new Task("ABCDEFGHIJ", NAME_20, DESCRIPTION_50);
        assertEquals("ABCDEFGHIJ", task.getTaskId());
        assertEquals(NAME_20, task.getName());
        assertEquals(DESCRIPTION_50, task.getDescription());
    }

    // ---------- Task ID ----------

    @Test
    public void testTaskIdTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("12345678901", NAME, DESCRIPTION));
    }

    @Test
    public void testTaskIdNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(null, NAME, DESCRIPTION));
    }

    @Test
    public void testTaskIdFieldIsFinal() throws NoSuchFieldException {
        // A final field can never be reassigned, no matter what methods exist
        Field idField = Task.class.getDeclaredField("taskId");
        assertTrue(Modifier.isFinal(idField.getModifiers()), "taskId must be final");
    }

    @Test
    public void testTaskIdUnchangedAfterUpdates() {
        Task task = validTask();
        task.setName("Send invoice");
        task.setDescription("Email the invoice to the customer");
        assertEquals(ID, task.getTaskId());
    }

    // ---------- Name ----------

    @Test
    public void testNameTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(ID, NAME_21, DESCRIPTION));
    }

    @Test
    public void testNameNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(ID, null, DESCRIPTION));
    }

    @Test
    public void testSetNameValid() {
        Task task = validTask();
        task.setName("Send invoice");
        assertEquals("Send invoice", task.getName());
        assertEquals(DESCRIPTION, task.getDescription()); // other field unchanged
    }

    @Test
    public void testSetNameNullRejected() {
        Task task = validTask();
        assertThrows(IllegalArgumentException.class, () -> task.setName(null));
        assertEquals(NAME, task.getName());
    }

    @Test
    public void testSetNameTooLongRejected() {
        Task task = validTask();
        assertThrows(IllegalArgumentException.class, () -> task.setName(NAME_21));
        assertEquals(NAME, task.getName());
    }

    // ---------- Description ----------

    @Test
    public void testDescriptionTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(ID, NAME, DESCRIPTION_51));
    }

    @Test
    public void testDescriptionNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(ID, NAME, null));
    }

    @Test
    public void testSetDescriptionValid() {
        Task task = validTask();
        task.setDescription("Email the invoice to the customer");
        assertEquals("Email the invoice to the customer", task.getDescription());
        assertEquals(NAME, task.getName()); // other field unchanged
    }

    @Test
    public void testSetDescriptionNullRejected() {
        Task task = validTask();
        assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));
        assertEquals(DESCRIPTION, task.getDescription());
    }

    @Test
    public void testSetDescriptionTooLongRejected() {
        Task task = validTask();
        assertThrows(IllegalArgumentException.class, () -> task.setDescription(DESCRIPTION_51));
        assertEquals(DESCRIPTION, task.getDescription());
    }
}
