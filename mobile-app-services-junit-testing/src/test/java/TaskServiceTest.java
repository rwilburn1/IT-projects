import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    private static final String ID = "1";
    private static final String NAME = "Call customer";
    private static final String DESCRIPTION = "Follow up about the order";
    private static final String MISSING_ID = "999";

    private static final String NAME_21 = "123456789012345678901";
    private static final String DESCRIPTION_51 =
            "123456789012345678901234567890123456789012345678901";

    private TaskService service;

    @BeforeEach
    public void setUp() {
        // Start each test with a fresh service holding one task
        service = new TaskService();
        service.addTask(new Task(ID, NAME, DESCRIPTION));
    }

    // Confirms the stored task still has its original name and description
    private void assertTaskUnchanged() {
        Task task = service.getTask(ID);
        assertEquals(NAME, task.getName());
        assertEquals(DESCRIPTION, task.getDescription());
    }

    // ---------- Add ----------

    @Test
    public void testAddTask() {
        service.addTask(new Task("2", "Send invoice", "Email the invoice"));
        Task added = service.getTask("2");
        assertNotNull(added);
        assertEquals("Send invoice", added.getName());
        assertEquals("Email the invoice", added.getDescription());
    }

    @Test
    public void testAddTaskWithDuplicateIdFails() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addTask(new Task(ID, "Send invoice", "Email the invoice")));
        assertTaskUnchanged();
    }

    @Test
    public void testAddNullTaskFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addTask(null));
    }

    // ---------- Get ----------

    @Test
    public void testGetTaskUnknownIdReturnsNull() {
        assertNull(service.getTask(MISSING_ID));
    }

    // ---------- Delete ----------

    @Test
    public void testDeleteTask() {
        service.deleteTask(ID);
        assertNull(service.getTask(ID));
    }

    @Test
    public void testDeleteNonexistentTaskFails() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask(MISSING_ID));
        assertNotNull(service.getTask(ID)); // existing task not affected
    }

    @Test
    public void testDeletedIdCanBeReused() {
        service.deleteTask(ID);
        service.addTask(new Task(ID, "Send invoice", "Email the invoice"));
        assertEquals("Send invoice", service.getTask(ID).getName());
    }

    // ---------- Successful updates ----------

    @Test
    public void testUpdateName() {
        service.updateName(ID, "Call supplier");
        Task task = service.getTask(ID);
        assertEquals("Call supplier", task.getName());
        assertEquals(DESCRIPTION, task.getDescription()); // other field unchanged
    }

    @Test
    public void testUpdateDescription() {
        service.updateDescription(ID, "Ask about the delivery date");
        Task task = service.getTask(ID);
        assertEquals("Ask about the delivery date", task.getDescription());
        assertEquals(NAME, task.getName()); // other field unchanged
    }

    // ---------- Updates on a missing ID ----------

    @Test
    public void testUpdateNameNonexistentTaskFails() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateName(MISSING_ID, "Call supplier"));
    }

    @Test
    public void testUpdateDescriptionNonexistentTaskFails() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateDescription(MISSING_ID, "Ask about the delivery date"));
    }

    // ---------- Updates with invalid values ----------

    @Test
    public void testUpdateNameNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateName(ID, null));
        assertTaskUnchanged();
    }

    @Test
    public void testUpdateNameTooLongRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateName(ID, NAME_21));
        assertTaskUnchanged();
    }

    @Test
    public void testUpdateDescriptionNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateDescription(ID, null));
        assertTaskUnchanged();
    }

    @Test
    public void testUpdateDescriptionTooLongRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateDescription(ID, DESCRIPTION_51));
        assertTaskUnchanged();
    }
}
