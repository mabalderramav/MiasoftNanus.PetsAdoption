package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

/**
 * Represents an exception that is thrown when a phone number is null or does not have a valid format
 * (an optional leading {@code +} followed by 10 to 15 digits).
 */
public class UserPhoneNumberFormatException extends UserDomainException {

    /**
     * Constructs a new UserPhoneNumberFormatException with the specified phone number.
     *
     * @param phoneNumber the phone number that caused the exception.
     */
    public UserPhoneNumberFormatException(String phoneNumber) {
        super(String.format("The phone number [%s] is not in a valid format.", phoneNumber));
    }
}
