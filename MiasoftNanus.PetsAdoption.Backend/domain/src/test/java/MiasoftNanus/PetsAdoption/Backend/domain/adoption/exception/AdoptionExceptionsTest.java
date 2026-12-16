package MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.DomainException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class AdoptionExceptionsTest {

    @Test
    void adoptionDomainException_should_wrapMessage() {
        AdoptionDomainException exception = new AdoptionDomainException("x");

        assertThat(exception)
                .isInstanceOf(DomainException.class)
                .hasMessage("Adoption domain exception occurred related to: [x]");
    }

    @Test
    void adoptionIdCannotBeNegative_should_describeId() {
        AdoptionIdCannotBeNegativeException exception = new AdoptionIdCannotBeNegativeException(-1);

        assertThat(exception)
                .isInstanceOf(AdoptionDomainException.class)
                .hasMessage("Adoption domain exception occurred related to: [Adoption id [-1] cannot be negative.]");
    }

    @Test
    void adoptionDateCannotBeNull_should_haveFixedMessage() {
        AdoptionDateCannotBeNullException exception = new AdoptionDateCannotBeNullException();

        assertThat(exception)
                .isInstanceOf(AdoptionDomainException.class)
                .hasMessage("Adoption domain exception occurred related to: [Adoption date cannot be null.]");
    }

    @Test
    void adoptionDateCannotBeInFuture_should_describeDate() {
        LocalDateTime adoptionDate = LocalDateTime.of(2026, 12, 17, 12, 0);

        AdoptionDateCannotBeInFutureException exception = new AdoptionDateCannotBeInFutureException(adoptionDate);

        assertThat(exception)
                .isInstanceOf(AdoptionDomainException.class)
                .hasMessage("Adoption domain exception occurred related to: "
                        + "[Adoption date [2026-12-17T12:00] cannot be in the future.]");
    }
}
