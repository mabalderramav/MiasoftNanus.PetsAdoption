package MiasoftNanus.PetsAdoption.Backend.domain.abstraction;

/**
 * Represents a generic exception related to the domain layer of the application.
 * This exception can be used to indicate errors or violations of business rules within the domain model.
 */
public class DomainException extends RuntimeException {

    /**
     * Constructs a new DomainException with the specified detail message.
     *
     * @param message the detail message.
     */
    public DomainException(String message) {
        super(message);
    }
}
