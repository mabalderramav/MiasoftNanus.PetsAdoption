package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

/**
 * Represents an exception that is thrown when a User entity is created without a phone number.
 */
public class UserPhoneCannotBeNullException extends UserDomainException {

    /**
     * Constructs a new UserPhoneCannotBeNullException with a default error message.
     */
    public UserPhoneCannotBeNullException() {
        super("User phone cannot be null.");
    }
}
