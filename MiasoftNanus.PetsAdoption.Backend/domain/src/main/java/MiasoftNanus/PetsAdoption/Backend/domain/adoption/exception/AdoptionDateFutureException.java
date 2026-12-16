package MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception;

/**
 * Represents an exception that is thrown when an Adoption entity is created with a future adoption date.
 * This exception extends the AdoptionDomainException and provides a specific error message indicating
 * that the adoption date must be in the future.
 */
public class AdoptionDateFutureException extends AdoptionDomainException {

    /**
     * Constructs a new AdoptionDateFutureException with a detailed message.
     */
    public AdoptionDateFutureException() {
        super("Adoption date must be in the future.");
    }
}
