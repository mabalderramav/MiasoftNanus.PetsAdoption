package MiasoftNanus.PetsAdoption.Backend.domain.adoption.entity;

import MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception.AdoptionDateCannotBeInFutureException;
import MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception.AdoptionDateCannotBeNullException;
import MiasoftNanus.PetsAdoption.Backend.domain.adoption.exception.AdoptionIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetReferenceIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserReferenceIdCannotBeNegativeException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AdoptionTest {

    private static final Clock CLOCK = Clock.fixed(Instant.parse("2026-12-16T12:00:00Z"), ZoneOffset.UTC);
    private static final LocalDateTime NOW = LocalDateTime.now(CLOCK);
    private static final LocalDateTime YESTERDAY = NOW.minusDays(1);

    static Stream<LocalDateTime> futureDates() {
        return Stream.of(NOW.plusNanos(1), NOW.plusDays(1));
    }

    @Test
    void create_should_returnAdoption_when_argumentsAreValid() {
        Adoption adoption = Adoption.create(1, 2, 3, YESTERDAY, CLOCK);

        assertThat(adoption.getId()).isEqualTo(1);
        assertThat(adoption.getPetId()).isEqualTo(2);
        assertThat(adoption.getUserId()).isEqualTo(3);
        assertThat(adoption.getAdoptionDate()).isEqualTo(YESTERDAY);
    }

    @Test
    void create_should_acceptDate_when_dateIsNow() {
        Adoption adoption = Adoption.create(1, 2, 3, NOW, CLOCK);

        assertThat(adoption.getAdoptionDate()).isEqualTo(NOW);
    }

    @Test
    void create_should_acceptZeroIds_when_idsAreZero() {
        Adoption adoption = Adoption.create(0, 0, 0, YESTERDAY, CLOCK);

        assertThat(adoption.getId()).isZero();
        assertThat(adoption.getPetId()).isZero();
        assertThat(adoption.getUserId()).isZero();
    }

    @Test
    void create_should_throwAdoptionIdCannotBeNegative_when_idIsNegative() {
        assertThatThrownBy(() -> Adoption.create(-1, 2, 3, YESTERDAY, CLOCK))
                .isInstanceOf(AdoptionIdCannotBeNegativeException.class)
                .hasMessage("Adoption domain exception occurred related to: [Adoption id [-1] cannot be negative.]");
    }

    @Test
    void create_should_throwPetReferenceIdCannotBeNegative_when_petIdIsNegative() {
        assertThatThrownBy(() -> Adoption.create(1, -1, 3, YESTERDAY, CLOCK))
                .isInstanceOf(PetReferenceIdCannotBeNegativeException.class)
                .hasMessage("Pet domain exception occurred related to: [Pet reference id [-1] cannot be negative.]");
    }

    @Test
    void create_should_throwUserReferenceIdCannotBeNegative_when_userIdIsNegative() {
        assertThatThrownBy(() -> Adoption.create(1, 2, -1, YESTERDAY, CLOCK))
                .isInstanceOf(UserReferenceIdCannotBeNegativeException.class)
                .hasMessage("User domain exception occurred related to: [User reference id [-1] cannot be negative.]");
    }

    @Test
    void create_should_throwAdoptionDateCannotBeNull_when_dateIsNull() {
        assertThatThrownBy(() -> Adoption.create(1, 2, 3, null, CLOCK))
                .isInstanceOf(AdoptionDateCannotBeNullException.class)
                .hasMessage("Adoption domain exception occurred related to: [Adoption date cannot be null.]");
    }

    @ParameterizedTest
    @MethodSource("futureDates")
    void create_should_throwAdoptionDateCannotBeInFuture_when_dateIsAfterNow(LocalDateTime adoptionDate) {
        assertThatThrownBy(() -> Adoption.create(1, 2, 3, adoptionDate, CLOCK))
                .isInstanceOf(AdoptionDateCannotBeInFutureException.class)
                .hasMessageContaining("[" + adoptionDate + "]");
    }

    @Test
    void create_should_throwNullPointer_when_clockIsNull() {
        assertThatThrownBy(() -> Adoption.create(1, 2, 3, YESTERDAY, null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("clock");
    }

    @Test
    void equals_should_beTrue_when_sameIdDifferentAttributes() {
        Adoption first = Adoption.create(1, 2, 3, YESTERDAY, CLOCK);
        Adoption second = Adoption.create(1, 4, 5, NOW, CLOCK);

        boolean equal = first.equals(second);

        assertThat(equal).isTrue();
        assertThat(first).hasSameHashCodeAs(second);
    }
}
