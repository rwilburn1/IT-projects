/**
 * Contact represents a single contact in the mobile application.
 *
 * Requirements:
 *  - contactId: required, unique, max 10 characters, not null, not updatable
 *  - firstName: required, max 10 characters, not null
 *  - lastName:  required, max 10 characters, not null
 *  - phone:     required, exactly 10 digits, not null
 *  - address:   required, max 30 characters, not null
 */
public class Contact {

    private static final int MAX_ID_LENGTH = 10;
    private static final int MAX_NAME_LENGTH = 10;
    private static final int PHONE_LENGTH = 10;
    private static final int MAX_ADDRESS_LENGTH = 30;

    // final with no setter, so the ID cannot be changed after creation
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        validateLength(contactId, "Contact ID", MAX_ID_LENGTH);
        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setFirstName(String firstName) {
        validateLength(firstName, "First name", MAX_NAME_LENGTH);
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        validateLength(lastName, "Last name", MAX_NAME_LENGTH);
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{" + PHONE_LENGTH + "}")) {
            throw new IllegalArgumentException("Phone must be exactly 10 digits");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        validateLength(address, "Address", MAX_ADDRESS_LENGTH);
        this.address = address;
    }

    // Throws if the value is null or longer than the maximum length
    private static void validateLength(String value, String fieldName, int maxLength) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " must not be null");
        }
        if (value.length() > maxLength) {
            throw new IllegalArgumentException(
                    fieldName + " must be no longer than " + maxLength + " characters");
        }
    }
}
