package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

/**
 * Represents a specific exception related to the User domain within the application.
 * This exception can be used to indicate errors or violations of business rules specific to User entities.
 */
public class UserPhoneNumberFormatException extends UserDomainException {

    /**
     * Constructs a new PhoneNumberFormatException with the specified phone number.
     *
     * @param phoneNumber the phone number that caused the exception.
     */
    public UserPhoneNumberFormatException(String phoneNumber) {
        super(String.format("The phone number [%s] is not in a valid format.", phoneNumber));
    }
}
