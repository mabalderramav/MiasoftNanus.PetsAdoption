package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject.Email;

/**
 * Represents an exception that is thrown when an email address is longer than
 * {@link Email#MAX_LENGTH} characters. Only the length is reported, not the value.
 */
public class UserEmailTooLongException extends UserDomainException {

    /**
     * Constructs a new UserEmailTooLongException with a detailed message.
     *
     * @param length the length of the rejected email address.
     */
    public UserEmailTooLongException(int length) {
        super(String.format("User email length [%d] exceeds the maximum of %d characters.", length, Email.MAX_LENGTH));
    }
}
