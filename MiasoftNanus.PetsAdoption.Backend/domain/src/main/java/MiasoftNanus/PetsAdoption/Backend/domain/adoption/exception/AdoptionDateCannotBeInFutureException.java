package MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception;

import java.time.LocalDateTime;

/**
 * Represents an exception that is thrown when an Adoption entity is created with an adoption date
 * in the future. The adoption date is the date on which the adoption takes place, so it must be
 * the current moment or a moment in the past.
 */
public class AdoptionDateCannotBeInFutureException extends AdoptionDomainException {

    /**
     * Constructs a new AdoptionDateCannotBeInFutureException with a detailed message.
     *
     * @param adoptionDate the future adoption date that caused the exception.
     */
    public AdoptionDateCannotBeInFutureException(LocalDateTime adoptionDate) {
        super(String.format("Adoption date [%s] cannot be in the future.", adoptionDate));
    }
}
