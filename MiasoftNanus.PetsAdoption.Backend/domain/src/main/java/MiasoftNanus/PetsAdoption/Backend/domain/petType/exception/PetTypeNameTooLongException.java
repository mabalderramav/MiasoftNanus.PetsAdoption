package MiasoftNanus.PetsAdoption.Backend.domain.petType.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.petType.entity.PetType;

/**
 * Represents an exception that is thrown when a PetType entity is created with a name longer than
 * {@link PetType#NAME_MAX_LENGTH} characters.
 */
public class PetTypeNameTooLongException extends PetTypeDomainException {

    /**
     * Constructs a new PetTypeNameTooLongException with a detailed message.
     *
     * @param length the length of the rejected name.
     */
    public PetTypeNameTooLongException(int length) {
        super(String.format("Pet type name length [%d] exceeds the maximum of %d characters.",
                length, PetType.NAME_MAX_LENGTH));
    }
}
