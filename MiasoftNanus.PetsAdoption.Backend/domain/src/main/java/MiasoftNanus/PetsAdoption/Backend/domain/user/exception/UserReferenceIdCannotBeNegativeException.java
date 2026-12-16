package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

/**
 * Represents an exception that is thrown when a User entity is created with a negative reference identifier.
 * This exception extends the UserDomainException and provides a specific error message indicating
 * that the User reference id cannot be negative.
 */
public class UserReferenceIdCannotBeNegativeException extends UserDomainException {

    /**
     * Constructs a new UserReferenceIdCannotBeNegative exception with a detailed message.
     *
     * @param id the negative reference identifier that caused the exception.
     */
    public UserReferenceIdCannotBeNegativeException(long id) {
        super(String.format("User reference id [%d] cannot be negative.", id));
    }
}
