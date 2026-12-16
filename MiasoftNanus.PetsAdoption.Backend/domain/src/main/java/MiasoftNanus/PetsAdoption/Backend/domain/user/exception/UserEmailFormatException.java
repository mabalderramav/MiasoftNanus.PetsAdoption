package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

/**
 * Represents a specific exception related to the User domain within the application.
 * This exception can be used to indicate errors or violations of business rules specific to User entities.
 */
public class UserEmailFormatException extends UserDomainException {

    /**
     * Constructs a new EmailFormatException with the specified email address.
     *
     * @param email the email address that caused the exception.
     */
    public UserEmailFormatException(String email) {
        super(String.format("The email address [%s] is not in a valid format.", email));
    }
}
