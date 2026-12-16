package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

/**
 * Represents an exception that is thrown when an email address is null or does not have a valid format.
 */
public class UserEmailFormatException extends UserDomainException {

    /**
     * Constructs a new UserEmailFormatException with the specified email address.
     *
     * @param email the email address that caused the exception.
     */
    public UserEmailFormatException(String email) {
        super(String.format("The email address [%s] is not in a valid format.", email));
    }
}
