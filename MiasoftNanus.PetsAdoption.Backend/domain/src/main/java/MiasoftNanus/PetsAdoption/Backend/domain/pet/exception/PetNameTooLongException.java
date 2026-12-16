package MiasoftNanus.PetsAdoption.Backend.domain.pet.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.pet.entity.Pet;

/**
 * Represents an exception that is thrown when a Pet entity is created with a name longer than
 * {@link Pet#NAME_MAX_LENGTH} characters.
 */
public class PetNameTooLongException extends PetDomainException {

    /**
     * Constructs a new PetNameTooLongException with a detailed message.
     *
     * @param length the length of the rejected name.
     */
    public PetNameTooLongException(int length) {
        super(String.format("Pet name length [%d] exceeds the maximum of %d characters.", length, Pet.NAME_MAX_LENGTH));
    }
}
