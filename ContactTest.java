import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Contact class.
 * Verifies valid object creation as well as boundary and null validation rules.
 */
public class ContactTest {

    /**
     * Verifies that a Contact with valid field lengths and formats initializes properly.
     */
    @Test
    public void testValidContactCreation() {
        Contact contact = new Contact("1234567890", "John", "Doe", "1234567890", "123 Main Street");
        assertEquals("1234567890", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    /**
     * Verifies that null or overly long (>10 chars) contact IDs throw an exception.
     */
    @Test
    public void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact(null, "John", "Doe", "1234567890", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("12345678901", "John", "Doe", "1234567890", "123 Main Street"));
    }

    /**
     * Verifies that null or overly long (>10 chars) first names throw an exception.
     */
    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", null, "Doe", "1234567890", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", "JohnathanDoe", "Doe", "1234567890", "123 Main Street"));
    }

    /**
     * Verifies that null or overly long (>10 chars) last names throw an exception.
     */
    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", "John", null, "1234567890", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", "John", "DoeJohnathan", "1234567890", "123 Main Street"));
    }

    /**
     * Verifies that null, non-10-digit, or non-numeric phone numbers throw an exception.
     */
    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", "John", "Doe", null, "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", "John", "Doe", "123456789", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", "John", "Doe", "12345678901", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", "John", "Doe", "12345abcde", "123 Main Street"));
    }

    /**
     * Verifies that null or overly long (>30 chars) addresses throw an exception.
     */
    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", "John", "Doe", "1234567890", null));
        assertThrows(IllegalArgumentException.class, () -> 
            new Contact("123", "John", "Doe", "1234567890", "1234567890123456789012345678901"));
    }
}

