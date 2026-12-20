import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ContactService class.
 * Verifies adding, deleting, updating, and error handling for in-memory contacts.
 */
public class ContactServiceTest {
    private ContactService service;
    private Contact contact;

    /**
     * Initializes a clean ContactService and sample Contact before each test case.
     */
    @BeforeEach
    public void setUp() {
        service = new ContactService();
        contact = new Contact("C001", "Jane", "Smith", "5551234567", "456 Oak Ave");
    }

    /**
     * Verifies that a valid contact is added and can be retrieved by ID.
     */
    @Test
    public void testAddContactSuccess() {
        service.addContact(contact);
        assertEquals(contact, service.getContact("C001"));
    }

    /**
     * Verifies that adding a null contact or duplicate contact ID throws an exception.
     */
    @Test
    public void testAddDuplicateOrNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
        service.addContact(contact);
        Contact duplicate = new Contact("C001", "Bob", "Brown", "5559876543", "789 Pine Rd");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
    }

    /**
     * Verifies deleting an existing contact and exception handling for missing/null IDs.
     */
    @Test
    public void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("C001");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("C001"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("C001"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    /**
     * Verifies updating first name, last name, phone, and address for an existing contact.
     */
    @Test
    public void testUpdateFields() {
        service.addContact(contact);
        service.updateFirstName("C001", "Alice");
        service.updateLastName("C001", "Johnson");
        service.updatePhone("C001", "9998887777");
        service.updateAddress("C001", "321 Elm St");

        Contact updated = service.getContact("C001");
        assertEquals("Alice", updated.getFirstName());
        assertEquals("Johnson", updated.getLastName());
        assertEquals("9998887777", updated.getPhone());
        assertEquals("321 Elm St", updated.getAddress());
    }

    /**
     * Verifies that attempting to update a non-existent or null contact ID throws an exception.
     */
    @Test
    public void testUpdateNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("INVALID", "Alice"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName(null, "Johnson"));
    }
}
