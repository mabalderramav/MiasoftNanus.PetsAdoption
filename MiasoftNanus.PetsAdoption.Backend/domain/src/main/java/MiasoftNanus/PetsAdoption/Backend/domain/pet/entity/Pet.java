package MiasoftNanus.PetsAdoption.Backend.domain.pet.entity;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.Entity;
import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetNameCannotBeNullOrBlankException;
import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetNameTooLongException;
import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetRangeAgeException;
import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeReferenceIdCannotBeNegativeException;
import lombok.Getter;
import lombok.ToString;

/**
 * Represents a pet entity in the adoption system.
 * This class extends the generic Entity class and adds specific attributes related to pets.
 */
@Getter
@ToString(callSuper = true)
public class Pet extends Entity {

    /**
     * Maximum number of characters allowed for the pet name.
     */
    public static final int NAME_MAX_LENGTH = 100;

    private final String name;
    private final int age;
    private final boolean available;
    private final long petTypeId;

    private Pet(final long id, final String name, final int age, final boolean available, final long petTypeId) {
        super(id);
        this.name = name;
        this.age = age;
        this.available = available;
        this.petTypeId = petTypeId;
    }

    /**
     * Static factory method to create a new instance of Pet.
     * Validates the input parameters before creating the object.
     *
     * @param id        the unique identifier of the pet.
     * @param name      the name of the pet.
     * @param age       the age of the pet.
     * @param available indicates whether the pet is available for adoption.
     * @param petTypeId the unique identifier of the pet type associated with this pet.
     * @return a new instance of Pet.
     * @throws PetIdCannotBeNegativeException              if the id is negative.
     * @throws PetNameCannotBeNullOrBlankException         if the name is null or blank.
     * @throws PetNameTooLongException                     if the name exceeds {@link #NAME_MAX_LENGTH} characters.
     * @throws PetRangeAgeException                        if the age is outside the valid range (0-20).
     * @throws PetTypeReferenceIdCannotBeNegativeException if the petTypeId is negative.
     */
    public static Pet create(final long id,
                             final String name,
                             final int age,
                             final boolean available,
                             final long petTypeId) {
        if (id < 0) {
            throw new PetIdCannotBeNegativeException(id);
        }

        if (name == null || name.isBlank()) {
            throw new PetNameCannotBeNullOrBlankException();
        }

        if (name.length() > NAME_MAX_LENGTH) {
            throw new PetNameTooLongException(name.length());
        }

        if (age < 0 || age > 20) {
            throw new PetRangeAgeException(age);
        }

        if (petTypeId < 0) {
            throw new PetTypeReferenceIdCannotBeNegativeException(petTypeId);
        }

        return new Pet(id, name, age, available, petTypeId);
    }
}
