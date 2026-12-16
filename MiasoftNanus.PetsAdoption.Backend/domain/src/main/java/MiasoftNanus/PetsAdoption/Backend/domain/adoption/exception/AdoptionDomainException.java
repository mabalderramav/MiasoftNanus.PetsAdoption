package MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.DomainException;

/**
 * Represents a specific exception related to the Adoption domain within the application.
 * This exception can be used to indicate errors or violations of business rules specific to Adoption entities.
 */
public class AdoptionDomainException extends DomainException {
    /**
     * Constructs a new AdoptionDomainException with the specified detail message.
     *
     * @param message the detail message.
     */
    public AdoptionDomainException(String message) {
        super(String.format("Adoption domain exception occurred related to: [%s]", message));
    }
}
