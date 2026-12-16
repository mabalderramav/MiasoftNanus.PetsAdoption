package MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception;

/**
 * Represents an exception that is thrown when an Adoption entity is created with a null adoption date.
 * This exception extends the AdoptionDomainException and provides a specific error message indicating
 * that the adoption date cannot be null.
 */
public class AdoptionDateCannotBeNullException extends AdoptionDomainException {

    /**
     * Constructs a new AdoptionDateCannotBeNull exception with a detailed message.
     */
    public AdoptionDateCannotBeNullException() {
        super("Adoption date cannot be null.");
    }
}
