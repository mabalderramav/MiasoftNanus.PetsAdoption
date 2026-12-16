package MiasoftNanus.PetsAdoption.Backend.domain.petType.entity;

import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeNameCannotBeNullOrBlankException;
import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeNameTooLongException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PetTypeTest {

    @Test
    void create_should_return_petType_when_argumentsAreValid() {
        PetType petType = PetType.create(1, "Dog");

        assertThat(petType.getId()).isEqualTo(1);
        assertThat(petType.getName()).isEqualTo("Dog");
    }

    @Test
    void create_should_acceptZeroId_when_idIsZero() {
        PetType petType = PetType.create(0, "Dog");

        assertThat(petType.getId()).isZero();
    }

    @Test
    void create_should_acceptName_when_lengthIsMax() {
        String name = "a".repeat(PetType.NAME_MAX_LENGTH);

        PetType petType = PetType.create(1, name);

        assertThat(petType.getName()).hasSize(100);
    }

    @Test
    void create_should_throwPetTypeIdCannotBeNegative_when_idIsNegative() {
        assertThatThrownBy(() -> PetType.create(-1, "Dog"))
                .isInstanceOf(PetTypeIdCannotBeNegativeException.class)
                .hasMessage("Pet type domain exception occurred related to: [Pet type id [-1] cannot be negative.]");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void create_should_throwPetTypeNameCannotBeNullOrBlank_when_nameIsNullOrBlank(String name) {
        assertThatThrownBy(() -> PetType.create(1, name))
                .isInstanceOf(PetTypeNameCannotBeNullOrBlankException.class)
                .hasMessage("Pet type domain exception occurred related to: [Pet type name cannot be null or blank.]");
    }

    @Test
    void create_should_throwPetTypeNameTooLong_when_nameExceedsMax() {
        String name = "a".repeat(PetType.NAME_MAX_LENGTH + 1);

        assertThatThrownBy(() -> PetType.create(1, name))
                .isInstanceOf(PetTypeNameTooLongException.class)
                .hasMessageContaining("[101]");
    }

    @Test
    void equals_should_beTrue_when_sameIdDifferentName() {
        PetType first = PetType.create(1, "Dog");
        PetType second = PetType.create(1, "Cat");

        boolean equal = first.equals(second);

        assertThat(equal).isTrue();
        assertThat(first).hasSameHashCodeAs(second);
    }
}
