package MiasoftNanus.PetsAdoption.Backend.domain.pet.entity;

import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetNameCannotBeNullOrBlankException;
import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetNameTooLongException;
import MiasoftNanus.PetsAdoption.Backend.domain.pet.exception.PetRangeAgeException;
import MiasoftNanus.PetsAdoption.Backend.domain.petType.exception.PetTypeReferenceIdCannotBeNegativeException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PetTest {

    @Test
    void create_should_returnPet_when_argumentsAreValid() {
        Pet pet = Pet.create(1, "Firulais", 3, true, 2);

        assertThat(pet.getId()).isEqualTo(1);
        assertThat(pet.getName()).isEqualTo("Firulais");
        assertThat(pet.getAge()).isEqualTo(3);
        assertThat(pet.isAvailable()).isTrue();
        assertThat(pet.getPetTypeId()).isEqualTo(2);
    }

    @Test
    void create_should_acceptZeroIds_when_idsAreZero() {
        Pet pet = Pet.create(0, "Firulais", 3, true, 0);

        assertThat(pet.getId()).isZero();
        assertThat(pet.getPetTypeId()).isZero();
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 20})
    void create_should_acceptAge_when_ageIsWithinBounds(int age) {
        Pet pet = Pet.create(1, "Firulais", age, true, 2);

        assertThat(pet.getAge()).isEqualTo(age);
    }

    @Test
    void create_should_keepAvailability_when_notAvailable() {
        Pet pet = Pet.create(1, "Firulais", 3, false, 2);

        assertThat(pet.isAvailable()).isFalse();
    }

    @Test
    void create_should_acceptName_when_lengthIsMax() {
        String name = "a".repeat(Pet.NAME_MAX_LENGTH);

        Pet pet = Pet.create(1, name, 3, true, 2);

        assertThat(pet.getName()).hasSize(100);
    }

    @Test
    void create_should_throwPetIdCannotBeNegative_when_idIsNegative() {
        assertThatThrownBy(() -> Pet.create(-1, "Firulais", 3, true, 2))
                .isInstanceOf(PetIdCannotBeNegativeException.class)
                .hasMessage("Pet domain exception occurred related to: [Pet id [-1] cannot be negative.]");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void create_should_throwPetNameCannotBeNullOrBlank_when_nameIsNullOrBlank(String name) {
        assertThatThrownBy(() -> Pet.create(1, name, 3, true, 2))
                .isInstanceOf(PetNameCannotBeNullOrBlankException.class)
                .hasMessage("Pet domain exception occurred related to: [Pet name cannot be null or blank.]");
    }

    @Test
    void create_should_throwPetNameTooLong_when_nameExceedsMax() {
        String name = "a".repeat(Pet.NAME_MAX_LENGTH + 1);

        assertThatThrownBy(() -> Pet.create(1, name, 3, true, 2))
                .isInstanceOf(PetNameTooLongException.class)
                .hasMessageContaining("[101]");
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 21})
    void create_should_throwPetRangeAge_when_ageIsOutOfRange(int age) {
        assertThatThrownBy(() -> Pet.create(1, "Firulais", age, true, 2))
                .isInstanceOf(PetRangeAgeException.class)
                .hasMessage("Pet domain exception occurred related to: [Pet age [" + age + "] must be between 0 and 20.]");
    }

    @Test
    void create_should_throwPetTypeReferenceIdCannotBeNegative_when_petTypeIdIsNegative() {
        assertThatThrownBy(() -> Pet.create(1, "Firulais", 3, true, -1))
                .isInstanceOf(PetTypeReferenceIdCannotBeNegativeException.class)
                .hasMessage("Pet type domain exception occurred related to: [Pet type reference id [-1] cannot be negative.]");
    }

    @Test
    void equals_should_beTrue_when_sameIdDifferentAttributes() {
        Pet first = Pet.create(1, "Firulais", 3, true, 2);
        Pet second = Pet.create(1, "Michi", 5, false, 4);

        boolean equal = first.equals(second);

        assertThat(equal).isTrue();
        assertThat(first).hasSameHashCodeAs(second);
    }

    @Test
    void equals_should_beFalse_when_differentId() {
        Pet first = Pet.create(1, "Firulais", 3, true, 2);
        Pet second = Pet.create(2, "Firulais", 3, true, 2);

        boolean equal = first.equals(second);

        assertThat(equal).isFalse();
    }
}
