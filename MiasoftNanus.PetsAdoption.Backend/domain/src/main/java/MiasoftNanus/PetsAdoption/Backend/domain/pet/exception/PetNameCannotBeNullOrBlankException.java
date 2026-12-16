package MiasoftNanus.PetsAdoption.Backend.domain.pet.exception;

/**
 * Represents a specific exception indicating that the name of a Pet cannot be null or blank.
 * This exception is thrown when an attempt is made to create or manipulate a Pet entity with
 * an invalid name.
 */
public class PetNameCannotBeNullOrBlankException extends PetDomainException {

    /**
     * Constructs a new PetNameCannotBeNullOrBlankException with a default error message.
     */
    public PetNameCannotBeNullOrBlankException() {
        super("Pet name cannot be null or blank.");
    }
}
