package MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception;

/**
 * Represents an exception that is thrown when an Adoption entity is created with a negative identifier.
 * This exception extends the AdoptionDomainException and provides a specific error message indicating
 * that the Adoption id cannot be negative.
 */
public class AdoptionIdCannotBeNegativeException extends AdoptionDomainException {

    /**
     * Constructs a new AdoptionIdCannotBeNegative exception with a detailed message.
     *
     * @param id the negative identifier that caused the exception.
     */
    public AdoptionIdCannotBeNegativeException(long id) {
        super(String.format("Adoption id [%d] cannot be negative.", id));
    }
}
