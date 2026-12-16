package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.DomainException;

/**
 * Represents a specific exception related to the User domain within the application.
 * This exception can be used to indicate errors or violations of business rules specific to User entities.
 */
public class UserDomainException extends DomainException {

    /**
     * Constructs a new UserDomainException with the specified detail message.
     *
     * @param message the detail message.
     */
    public UserDomainException(String message) {
        super(String.format("User domain exception occurred related to: [%s]", message));
    }
}
