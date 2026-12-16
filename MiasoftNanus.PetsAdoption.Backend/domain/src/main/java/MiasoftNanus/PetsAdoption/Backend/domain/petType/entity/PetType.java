package MiasoftNanus.PetsAdoption.Backend.domain.petType.entity;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.Entity;
import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeNameCannotBeNullOrBlankException;
import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeNameTooLongException;
import lombok.Getter;
import lombok.ToString;

/**
 * Represents a type of pet in the adoption system.
 * This class extends the generic Entity class and adds specific attributes related to pet types.
 */
@Getter
@ToString(callSuper = true)
public class PetType extends Entity {

    /**
     * Maximum number of characters allowed for the pet type name.
     */
    public static final int NAME_MAX_LENGTH = 100;

    private final String name;

    private PetType(final long id, final String name) {
        super(id);
        this.name = name;
    }

    /**
     * Static factory method to create a new instance of PetType.
     * Validates the input parameters before creating the object.
     *
     * @param id   the unique identifier of the pet type.
     * @param name the name of the pet type.
     * @return a new instance of PetType.
     * @throws PetTypeIdCannotBeNegativeException      if the id is negative.
     * @throws PetTypeNameCannotBeNullOrBlankException if the name is null or blank.
     * @throws PetTypeNameTooLongException             if the name exceeds {@link #NAME_MAX_LENGTH} characters.
     */
    public static PetType create(final long id, final String name) {
        if (id < 0) {
            throw new PetTypeIdCannotBeNegativeException(id);
        }

        if (name == null || name.isBlank()) {
            throw new PetTypeNameCannotBeNullOrBlankException();
        }

        if (name.length() > NAME_MAX_LENGTH) {
            throw new PetTypeNameTooLongException(name.length());
        }

        return new PetType(id, name);
    }
}
