import java.util.HashMap;
import java.util.Map;

/**
 * ContactService stores contacts in memory and supports adding,
 * deleting, and updating contacts by contact ID.
 */
public class ContactService {

    // In-memory storage, keyed by contact ID
    private final Map<String, Contact> contacts = new HashMap<>();

    /** Adds a contact. The contact ID must be unique. */
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException(
                    "Contact ID already exists: " + contact.getContactId());
        }
        contacts.put(contact.getContactId(), contact);
    }

    /** Deletes the contact with the given ID. */
    public void deleteContact(String contactId) {
        findContact(contactId);
        contacts.remove(contactId);
    }

    public void updateFirstName(String contactId, String firstName) {
        findContact(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        findContact(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        findContact(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        findContact(contactId).setAddress(address);
    }

    /** Returns the contact with the given ID, or null if none exists. */
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // Returns the contact or throws if the ID is not found
    private Contact findContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID not found: " + contactId);
        }
        return contact;
    }
}
