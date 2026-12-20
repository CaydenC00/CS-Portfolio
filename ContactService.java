import java.util.HashMap;
import java.util.Map;

/**
 * Service class for managing Contact objects in memory.
 * Supports adding, deleting, retrieving, and updating contacts by unique contact ID.
 */
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    /**
     * Adds a new contact to the in-memory store if its ID is unique.
     *
     * @param contact The Contact object to add.
     * @throws IllegalArgumentException if the contact is null or the contact ID already exists.
     */
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null.");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists.");
        }
        contacts.put(contact.getContactId(), contact);
    }

    /**
     * Deletes an existing contact matching the specified contact ID.
     *
     * @param contactId The unique ID of the contact to remove.
     * @throws IllegalArgumentException if contactId is null or not found.
     */
    public void deleteContact(String contactId) {
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID does not exist.");
        }
        contacts.remove(contactId);
    }

    /**
     * Updates the first name of an existing contact.
     *
     * @param contactId The unique ID of the contact to update.
     * @param firstName The new first name to assign.
     * @throws IllegalArgumentException if the contact ID does not exist or firstName is invalid.
     */
    public void updateFirstName(String contactId, String firstName) {
        getContact(contactId).setFirstName(firstName);
    }

    /**
     * Updates the last name of an existing contact.
     *
     * @param contactId The unique ID of the contact to update.
     * @param lastName  The new last name to assign.
     * @throws IllegalArgumentException if the contact ID does not exist or lastName is invalid.
     */
    public void updateLastName(String contactId, String lastName) {
        getContact(contactId).setLastName(lastName);
    }

    /**
     * Updates the phone number of an existing contact.
     *
     * @param contactId The unique ID of the contact to update.
     * @param phone     The new 10-digit phone number to assign.
     * @throws IllegalArgumentException if the contact ID does not exist or phone is invalid.
     */
    public void updatePhone(String contactId, String phone) {
        getContact(contactId).setPhone(phone);
    }

    /**
     * Updates the address of an existing contact.
     *
     * @param contactId The unique ID of the contact to update.
     * @param address   The new street address to assign.
     * @throws IllegalArgumentException if the contact ID does not exist or address is invalid.
     */
    public void updateAddress(String contactId, String address) {
        getContact(contactId).setAddress(address);
    }

    /**
     * Retrieves a contact by its unique contact ID.
     *
     * @param contactId The unique ID of the contact to look up.
     * @return The matching Contact instance.
     * @throws IllegalArgumentException if contactId is null or no matching contact is found.
     */
    public Contact getContact(String contactId) {
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID does not exist.");
        }
        return contacts.get(contactId);
    }
}
