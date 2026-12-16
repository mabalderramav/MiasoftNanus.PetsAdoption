package MiasoftNanus.PetsAdoption.Backend.domain.petType.exception;

/**
 * Represents a specific exception indicating that the name of a PetType cannot be null or blank.
 * This exception is thrown when an attempt is made to create or manipulate a PetType entity with
 * an invalid name.
 */
public class PetTypeNameCannotBeNullOrBlankException extends PetTypeDomainException {

    /**
     * Constructs a new PetTypeNameCannotBeNullOrBlankException with a default error message.
     */
    public PetTypeNameCannotBeNullOrBlankException() {
        super("Name of PetType cannot be null or blank.");
    }
}
