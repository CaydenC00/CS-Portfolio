/**
 * Represents a contact entity in the mobile application.
 * Enforces validation constraints on contact ID, first name, last name, phone number, and address.
 */
public class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    /**
     * Constructs a new Contact instance with validated fields.
     *
     * @param contactId Unique identifier for the contact (max 10 characters, non-null, non-updatable).
     * @param firstName Contact's first name (max 10 characters, non-null).
     * @param lastName  Contact's last name (max 10 characters, non-null).
     * @param phone     Contact's phone number (exactly 10 digits, non-null).
     * @param address   Contact's street address (max 30 characters, non-null).
     * @throws IllegalArgumentException if any parameter violates length, format, or null constraints.
     */
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Contact ID must not be null and cannot exceed 10 characters.");
        }
        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    /**
     * Retrieves the unique contact ID.
     *
     * @return The immutable contact ID string.
     */
    public String getContactId() {
        return contactId;
    }

    /**
     * Retrieves the contact's first name.
     *
     * @return The first name string.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Updates the contact's first name after validating length and null constraints.
     *
     * @param firstName The new first name (max 10 characters, non-null).
     * @throws IllegalArgumentException if firstName is null or longer than 10 characters.
     */
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("First name must not be null and cannot exceed 10 characters.");
        }
        this.firstName = firstName;
    }

    /**
     * Retrieves the contact's last name.
     *
     * @return The last name string.
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Updates the contact's last name after validating length and null constraints.
     *
     * @param lastName The new last name (max 10 characters, non-null).
     * @throws IllegalArgumentException if lastName is null or longer than 10 characters.
     */
    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Last name must not be null and cannot exceed 10 characters.");
        }
        this.lastName = lastName;
    }

    /**
     * Retrieves the contact's 10-digit phone number.
     *
     * @return The phone number string.
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Updates the contact's phone number after validating that it contains exactly 10 digits.
     *
     * @param phone The new phone number (exactly 10 digits, non-null).
     * @throws IllegalArgumentException if phone is null or not exactly 10 numeric digits.
     */
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must not be null and must be exactly 10 digits.");
        }
        this.phone = phone;
    }

    /**
     * Retrieves the contact's address.
     *
     * @return The address string.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Updates the contact's address after validating length and null constraints.
     *
     * @param address The new address (max 30 characters, non-null).
     * @throws IllegalArgumentException if address is null or longer than 30 characters.
     */
    public void setAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Address must not be null and cannot exceed 30 characters.");
        }
        this.address = address;
    }
}
