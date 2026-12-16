package MiasoftNanus.PetsAdoption.Backend.domain.petType.exception;

/**
 * Represents an exception that is thrown when a PetType entity is created with a negative identifier.
 * This exception extends the PetTypeDomainException and provides a specific error message indicating
 * that the PetType id cannot be negative.
 */
public class PetTypeIdCannotBeNegativeException extends PetTypeDomainException {
    /**
     * Constructs a new PetTypeIdCannotBeNegative exception with a detailed message.
     *
     * @param id the negative identifier that caused the exception.
     */
    public PetTypeIdCannotBeNegativeException(long id) {
        super(String.format("Pet type id [%d] cannot be negative.", id));
    }
}
