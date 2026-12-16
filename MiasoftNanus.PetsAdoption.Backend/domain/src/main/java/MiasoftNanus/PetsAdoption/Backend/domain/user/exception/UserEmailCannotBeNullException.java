package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

/**
 * Represents an exception that is thrown when a User entity is created without an email address.
 */
public class UserEmailCannotBeNullException extends UserDomainException {

    /**
     * Constructs a new UserEmailCannotBeNullException with a default error message.
     */
    public UserEmailCannotBeNullException() {
        super("User email cannot be null.");
    }
}
