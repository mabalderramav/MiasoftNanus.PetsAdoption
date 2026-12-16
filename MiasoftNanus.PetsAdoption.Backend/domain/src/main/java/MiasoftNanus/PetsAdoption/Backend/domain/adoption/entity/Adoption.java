package MiasoftNanus.PetsAdoption.Backend.domain.adoption.entity;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.Entity;
import MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception.AdoptionDateCannotBeNullException;
import MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception.AdoptionDateFutureException;
import MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception.AdoptionIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetReferenceIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserReferenceIdCannotBeNegativeException;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * Represents an adoption entity in the Pets Adoption system.
 * This class encapsulates the details of an adoption, including the pet ID, user ID, and adoption date.
 * It extends the base Entity class and provides validation for its fields.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class Adoption extends Entity {

    private final long petId;
    private final long userId;
    private final LocalDateTime adoptionDate;

    private Adoption(final long id, final long petId, final long userId, final LocalDateTime adoptionDate) {
        super(id);
        this.petId = petId;
        this.userId = userId;
        this.adoptionDate = adoptionDate;
    }

    /**
     * Factory method to create a new Adoption instance.
     *
     * @param id           the unique identifier for the adoption.
     * @param petId        the identifier of the pet being adopted.
     * @param userId       the identifier of the user adopting the pet.
     * @param adoptionDate the date and time of the adoption.
     * @return a new Adoption instance with the specified parameters.
     * @throws AdoptionIdCannotBeNegativeException      if the id is negative.
     * @throws PetReferenceIdCannotBeNegativeException  if the petId is negative.
     * @throws UserReferenceIdCannotBeNegativeException if the userId is negative.
     * @throws AdoptionDateCannotBeNullException        if the adoptionDate is null.
     * @throws AdoptionDateFutureException              if the adoptionDate is not in the future.
     */
    public static Adoption create(final long id,
                                  final long petId,
                                  final long userId,
                                  final LocalDateTime adoptionDate) {
        if (id < 0) {
            throw new AdoptionIdCannotBeNegativeException(id);
        }
        if (petId < 0) {
            throw new PetReferenceIdCannotBeNegativeException(petId);
        }
        if (userId < 0) {
            throw new UserReferenceIdCannotBeNegativeException(userId);
        }
        if (adoptionDate == null) {
            throw new AdoptionDateCannotBeNullException();
        }

        if (!adoptionDate.isAfter(LocalDateTime.now(ZoneId.systemDefault()))) {
            throw new AdoptionDateFutureException();
        }

        return new Adoption(id, petId, userId, adoptionDate);
    }
}
