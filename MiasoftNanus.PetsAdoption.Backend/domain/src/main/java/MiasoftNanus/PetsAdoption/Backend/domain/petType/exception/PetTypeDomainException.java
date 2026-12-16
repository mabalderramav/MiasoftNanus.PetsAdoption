package MiasoftNanus.PetsAdoption.Backend.domain.petType.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.DomainException;

/**
 * Represents a specific exception related to the PetType domain within the application.
 * This exception can be used to indicate errors or violations of business rules specific to PetType entities.
 */
public class PetTypeDomainException extends DomainException {

    /**
     * Constructs a new PetTypeDomainException with the specified detail message.
     *
     * @param message the detail message.
     */
    public PetTypeDomainException(String message) {
        super(String.format("Pet type domain exception occurred related to: [%s]", message));
    }
}
