import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

public class ContactTest {

    private static final String ID = "1234567890";        // 10 chars
    private static final String FIRST = "Robert";
    private static final String LAST = "Smith";
    private static final String PHONE = "5551234567";     // 10 digits
    private static final String ADDRESS = "123 Main St";

    private static final String NAME_11 = "Abcdefghijk";
    private static final String ADDRESS_31 = "1234567890123456789012345678901";

    private Contact validContact() {
        return new Contact(ID, FIRST, LAST, PHONE, ADDRESS);
    }

    // Confirms every field except the one named still has its original value
    private void assertOtherFieldsUnchanged(Contact contact, String changedField) {
        if (!changedField.equals("firstName")) assertEquals(FIRST, contact.getFirstName());
        if (!changedField.equals("lastName"))  assertEquals(LAST, contact.getLastName());
        if (!changedField.equals("phone"))     assertEquals(PHONE, contact.getPhone());
        if (!changedField.equals("address"))   assertEquals(ADDRESS, contact.getAddress());
    }

    // ---------- Valid creation ----------

    @Test
    public void testContactCreatedWithValidValues() {
        Contact contact = validContact();
        assertEquals(ID, contact.getContactId());
        assertEquals(FIRST, contact.getFirstName());
        assertEquals(LAST, contact.getLastName());
        assertEquals(PHONE, contact.getPhone());
        assertEquals(ADDRESS, contact.getAddress());
    }

    @Test
    public void testFieldsAtMaximumLengthAreAccepted() {
        Contact contact = new Contact("ABCDEFGHIJ", "Abcdefghij", "Klmnopqrst",
                "0123456789", "123456789012345678901234567890");
        assertEquals("ABCDEFGHIJ", contact.getContactId());
        assertEquals("Abcdefghij", contact.getFirstName());
        assertEquals("Klmnopqrst", contact.getLastName());
        assertEquals("123456789012345678901234567890", contact.getAddress());
    }

    // ---------- Contact ID ----------

    @Test
    public void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", FIRST, LAST, PHONE, ADDRESS));
    }

    @Test
    public void testContactIdNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, FIRST, LAST, PHONE, ADDRESS));
    }

    @Test
    public void testContactIdFieldIsFinal() throws NoSuchFieldException {
        // A final field can never be reassigned, no matter what methods exist
        Field idField = Contact.class.getDeclaredField("contactId");
        assertTrue(Modifier.isFinal(idField.getModifiers()), "contactId must be final");
    }

    @Test
    public void testContactIdUnchangedAfterUpdates() {
        Contact contact = validContact();
        contact.setFirstName("John");
        contact.setLastName("Jones");
        contact.setPhone("9998887777");
        contact.setAddress("456 Oak Ave");
        assertEquals(ID, contact.getContactId());
    }

    // ---------- First name ----------

    @Test
    public void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, NAME_11, LAST, PHONE, ADDRESS));
    }

    @Test
    public void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, null, LAST, PHONE, ADDRESS));
    }

    @Test
    public void testSetFirstNameValid() {
        Contact contact = validContact();
        contact.setFirstName("John");
        assertEquals("John", contact.getFirstName());
        assertOtherFieldsUnchanged(contact, "firstName");
    }

    @Test
    public void testSetFirstNameNullRejected() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertEquals(FIRST, contact.getFirstName());
    }

    @Test
    public void testSetFirstNameTooLongRejected() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(NAME_11));
        assertEquals(FIRST, contact.getFirstName());
    }

    // ---------- Last name ----------

    @Test
    public void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, NAME_11, PHONE, ADDRESS));
    }

    @Test
    public void testLastNameNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, null, PHONE, ADDRESS));
    }

    @Test
    public void testSetLastNameValid() {
        Contact contact = validContact();
        contact.setLastName("Jones");
        assertEquals("Jones", contact.getLastName());
        assertOtherFieldsUnchanged(contact, "lastName");
    }

    @Test
    public void testSetLastNameNullRejected() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertEquals(LAST, contact.getLastName());
    }

    @Test
    public void testSetLastNameTooLongRejected() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(NAME_11));
        assertEquals(LAST, contact.getLastName());
    }

    // ---------- Phone ----------

    @Test
    public void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, "555123456", ADDRESS));
    }

    @Test
    public void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, "55512345678", ADDRESS));
    }

    @Test
    public void testPhoneNotAllDigits() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, "555-123-45", ADDRESS));
    }

    @Test
    public void testPhoneNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, null, ADDRESS));
    }

    @Test
    public void testSetPhoneValid() {
        Contact contact = validContact();
        contact.setPhone("9998887777");
        assertEquals("9998887777", contact.getPhone());
        assertOtherFieldsUnchanged(contact, "phone");
    }

    @Test
    public void testSetPhoneNullRejected() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertEquals(PHONE, contact.getPhone());
    }

    @Test
    public void testSetPhoneTooShortRejected() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123"));
        assertEquals(PHONE, contact.getPhone());
    }

    @Test
    public void testSetPhoneNotDigitsRejected() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("abcdefghij"));
        assertEquals(PHONE, contact.getPhone());
    }

    // ---------- Address ----------

    @Test
    public void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, PHONE, ADDRESS_31));
    }

    @Test
    public void testAddressNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, PHONE, null));
    }

    @Test
    public void testSetAddressValid() {
        Contact contact = validContact();
        contact.setAddress("456 Oak Ave");
        assertEquals("456 Oak Ave", contact.getAddress());
        assertOtherFieldsUnchanged(contact, "address");
    }

    @Test
    public void testSetAddressNullRejected() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertEquals(ADDRESS, contact.getAddress());
    }

    @Test
    public void testSetAddressTooLongRejected() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(ADDRESS_31));
        assertEquals(ADDRESS, contact.getAddress());
    }
}
