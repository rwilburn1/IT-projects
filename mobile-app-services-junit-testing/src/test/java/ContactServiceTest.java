import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private static final String ID = "1";
    private static final String FIRST = "Robert";
    private static final String LAST = "Smith";
    private static final String PHONE = "5551234567";
    private static final String ADDRESS = "123 Main St";
    private static final String MISSING_ID = "999";

    private static final String NAME_11 = "Abcdefghijk";
    private static final String ADDRESS_31 = "1234567890123456789012345678901";

    private ContactService service;

    @BeforeEach
    public void setUp() {
        // Start each test with a fresh service holding one contact
        service = new ContactService();
        service.addContact(new Contact(ID, FIRST, LAST, PHONE, ADDRESS));
    }

    // Confirms every field except the one named still has its original value
    private void assertOtherFieldsUnchanged(String changedField) {
        Contact contact = service.getContact(ID);
        if (!changedField.equals("firstName")) assertEquals(FIRST, contact.getFirstName());
        if (!changedField.equals("lastName"))  assertEquals(LAST, contact.getLastName());
        if (!changedField.equals("phone"))     assertEquals(PHONE, contact.getPhone());
        if (!changedField.equals("address"))   assertEquals(ADDRESS, contact.getAddress());
    }

    // Confirms the stored contact still has all of its original values
    private void assertContactUnchanged() {
        assertOtherFieldsUnchanged("none");
    }

    // ---------- Add ----------

    @Test
    public void testAddContact() {
        service.addContact(new Contact("2", "Jane", "Doe", "5559876543", "456 Oak Ave"));
        Contact added = service.getContact("2");
        assertNotNull(added);
        assertEquals("Jane", added.getFirstName());
    }

    @Test
    public void testAddContactWithDuplicateIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(
                new Contact(ID, "Jane", "Doe", "5559876543", "456 Oak Ave")));
        assertContactUnchanged();
    }

    @Test
    public void testAddNullContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    // ---------- Get ----------

    @Test
    public void testGetContactUnknownIdReturnsNull() {
        assertNull(service.getContact(MISSING_ID));
    }

    // ---------- Delete ----------

    @Test
    public void testDeleteContact() {
        service.deleteContact(ID);
        assertNull(service.getContact(ID));
    }

    @Test
    public void testDeleteNonexistentContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(MISSING_ID));
        assertNotNull(service.getContact(ID)); // existing contact not affected
    }

    @Test
    public void testDeletedIdCanBeReused() {
        service.deleteContact(ID);
        service.addContact(new Contact(ID, "Jane", "Doe", "5559876543", "456 Oak Ave"));
        assertEquals("Jane", service.getContact(ID).getFirstName());
    }

    // ---------- Successful updates ----------

    @Test
    public void testUpdateFirstName() {
        service.updateFirstName(ID, "John");
        assertEquals("John", service.getContact(ID).getFirstName());
        assertOtherFieldsUnchanged("firstName");
    }

    @Test
    public void testUpdateLastName() {
        service.updateLastName(ID, "Jones");
        assertEquals("Jones", service.getContact(ID).getLastName());
        assertOtherFieldsUnchanged("lastName");
    }

    @Test
    public void testUpdatePhone() {
        service.updatePhone(ID, "9998887777");
        assertEquals("9998887777", service.getContact(ID).getPhone());
        assertOtherFieldsUnchanged("phone");
    }

    @Test
    public void testUpdateAddress() {
        service.updateAddress(ID, "789 Pine Rd");
        assertEquals("789 Pine Rd", service.getContact(ID).getAddress());
        assertOtherFieldsUnchanged("address");
    }

    // ---------- Updates on a missing ID ----------

    @Test
    public void testUpdateFirstNameNonexistentContactFails() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName(MISSING_ID, "John"));
    }

    @Test
    public void testUpdateLastNameNonexistentContactFails() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateLastName(MISSING_ID, "Jones"));
    }

    @Test
    public void testUpdatePhoneNonexistentContactFails() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone(MISSING_ID, "9998887777"));
    }

    @Test
    public void testUpdateAddressNonexistentContactFails() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress(MISSING_ID, "789 Pine Rd"));
    }

    // ---------- Updates with invalid values ----------

    @Test
    public void testUpdateFirstNameNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName(ID, null));
        assertContactUnchanged();
    }

    @Test
    public void testUpdateFirstNameTooLongRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName(ID, NAME_11));
        assertContactUnchanged();
    }

    @Test
    public void testUpdateLastNameNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName(ID, null));
        assertContactUnchanged();
    }

    @Test
    public void testUpdateLastNameTooLongRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName(ID, NAME_11));
        assertContactUnchanged();
    }

    @Test
    public void testUpdatePhoneNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone(ID, null));
        assertContactUnchanged();
    }

    @Test
    public void testUpdatePhoneInvalidRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone(ID, "123"));
        assertContactUnchanged();
    }

    @Test
    public void testUpdateAddressNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress(ID, null));
        assertContactUnchanged();
    }

    @Test
    public void testUpdateAddressTooLongRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress(ID, ADDRESS_31));
        assertContactUnchanged();
    }
}
