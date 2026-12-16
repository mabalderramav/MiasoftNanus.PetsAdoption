package MiasoftNanus.PetsAdoption.Backend.domain.pet.exception;

/**
 * Represents an exception that is thrown when a Pet entity is created with a negative identifier.
 * This exception extends the PetDomainException and provides a specific error message indicating
 * that the Pet id cannot be negative.
 */
public class PetIdCannotBeNegativeException extends PetDomainException {

    /**
     * Constructs a new PetIdCannotBeNegative exception with a detailed message.
     *
     * @param id the negative identifier that caused the exception.
     */
    public PetIdCannotBeNegativeException(long id) {
        super(String.format("Pet id [%d] cannot be negative.", id));
    }
}
