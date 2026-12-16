package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.user.entity.User;

/**
 * Represents an exception that is thrown when a User entity is created with a name longer than
 * {@link User#NAME_MAX_LENGTH} characters.
 */
public class UserNameTooLongException extends UserDomainException {

    /**
     * Constructs a new UserNameTooLongException with a detailed message.
     *
     * @param length the length of the rejected name.
     */
    public UserNameTooLongException(int length) {
        super(String.format("User name length [%d] exceeds the maximum of %d characters.", length, User.NAME_MAX_LENGTH));
    }
}
