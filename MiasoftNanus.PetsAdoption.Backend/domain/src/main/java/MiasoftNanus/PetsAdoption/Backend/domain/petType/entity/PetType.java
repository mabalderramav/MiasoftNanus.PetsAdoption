package MiasoftNanus.PetsAdoption.Backend.domain.petType.entity;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.Entity;
import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeNameCannotBeNullOrBlankException;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Represents a type of pet in the adoption system.
 * This class extends the generic Entity class and adds specific attributes related to pet types.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PetType extends Entity {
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
     * @throws PetTypeIdCannotBeNegativeException               if the id is negative.
     * @throws PetTypeNameCannotBeNullOrBlankException if the name is null or blank.
     */
    public static PetType create(final long id, final String name) {
        if (id < 0) {
            throw new PetTypeIdCannotBeNegativeException(id);
        }

        if (name == null || name.isBlank()) {
            throw new PetTypeNameCannotBeNullOrBlankException();
        }

        return new PetType(id, name);
    }
}
