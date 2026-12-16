package MiasoftNanus.PetsAdoption.Backend.domain.pet.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.DomainException;

/**
 * Represents a specific exception related to the Pet domain within the application.
 * This exception can be used to indicate errors or violations of business rules specific to Pet entities.
 */
public class PetDomainException extends DomainException {

    /**
     * Constructs a new PetDomainException with the specified detail message.
     *
     * @param message the detail message.
     */
    public PetDomainException(String message) {
        super(String.format("Pet domain exception occurred related to: [%s]", message));
    }
}
