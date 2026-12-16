package MiasoftNanus.PetsAdoption.Backend.domain.petType.exception;

/**
 * Exception thrown when a pet type reference ID is negative.
 * This exception extends the PetTypeDomainException and provides a specific error message
 * indicating that the provided pet type reference ID cannot be negative.
 */
public class PetTypeReferenceIdCannotBeNegativeException extends PetTypeDomainException {
    /**
     * Constructs a new PetTypeReferenceIdCannotBeNegative exception with a detailed message.
     *
     * @param id the negative pet type reference ID that caused the exception.
     */
    public PetTypeReferenceIdCannotBeNegativeException(long id) {
        super(String.format("Pet type reference id: [%d] cannot be negative.", id));
    }
}
