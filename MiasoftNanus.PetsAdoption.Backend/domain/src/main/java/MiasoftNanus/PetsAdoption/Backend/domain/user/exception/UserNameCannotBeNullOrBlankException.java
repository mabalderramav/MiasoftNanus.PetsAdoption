package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

/**
 * Represents a specific exception indicating that the name of a User cannot be null or blank.
 * This exception is thrown when an attempt is made to create or manipulate a User entity with
 * an invalid name.
 */
public class UserNameCannotBeNullOrBlankException extends UserDomainException {
    /**
     * Constructs a new UserNameCannotBeNullOrBlankException with a default error message.
     */
    public UserNameCannotBeNullOrBlankException() {
        super("User name cannot be null or blank.");
    }
}
