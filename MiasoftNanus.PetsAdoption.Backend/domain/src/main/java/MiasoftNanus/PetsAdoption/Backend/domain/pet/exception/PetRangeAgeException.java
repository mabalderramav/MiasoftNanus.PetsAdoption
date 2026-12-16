package MiasoftNanus.PetsAdoption.Backend.domain.pet.exception;

/**
 * Represents an exception that is thrown when a Pet entity is created with an age outside the valid range.
 * This exception extends the PetDomainException and provides a specific error message indicating
 * that the Pet age must be between 0 and 20.
 */
public class PetRangeAgeException extends PetDomainException {

    /**
     * Constructs a new PetRangeAgeException with a detailed message.
     *
     * @param age the invalid age that caused the exception.
     */
    public PetRangeAgeException(int age) {
        super(String.format("Pet age [%d] must be between 0 and 20.", age));
    }
}
