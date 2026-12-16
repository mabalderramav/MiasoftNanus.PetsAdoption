package MiasoftNanus.PetsAdoption.Backend.domain.pet.exception;

/**
 * Represents an exception that is thrown when a Pet entity is created with a negative reference identifier.
 * This exception extends the PetDomainException and provides a specific error message indicating
 * that the Pet reference id cannot be negative.
 */
public class PetReferenceIdCannotBeNegativeException extends PetDomainException {

    /**
     * Constructs a new PetReferenceIdCannotBeNegative exception with a detailed message.
     *
     * @param id the negative reference identifier that caused the exception.
     */
    public PetReferenceIdCannotBeNegativeException(long id) {
        super(String.format("Pet reference id [%d] cannot be negative.", id));

    }
}
