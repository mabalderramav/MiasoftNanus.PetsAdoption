package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

/**
 * Represents an exception that is thrown when a User entity is created with a negative identifier.
 * This exception extends the UserDomainException and provides a specific error message indicating
 * that the User id cannot be negative.
 */
public class UserIdCannotBeNegativeException extends UserDomainException {

    /**
     * Constructs a new UserIdCannotBeNegative exception with a detailed message.
     *
     * @param id the negative identifier that caused the exception.
     */
    public UserIdCannotBeNegativeException(long id) {
        super(String.format("User id [%d] cannot be negative.", id));
    }
}
