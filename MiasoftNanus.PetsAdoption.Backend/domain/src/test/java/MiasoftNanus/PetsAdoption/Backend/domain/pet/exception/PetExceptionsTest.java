package MiasoftNanus.PetsAdoption.Backend.domain.pet.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.DomainException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PetExceptionsTest {

    @Test
    void petDomainException_should_wrapMessage() {
        PetDomainException exception = new PetDomainException("x");

        assertThat(exception)
                .isInstanceOf(DomainException.class)
                .hasMessage("Pet domain exception occurred related to: [x]");
    }

    @Test
    void petIdCannotBeNegative_should_describeId() {
        PetIdCannotBeNegativeException exception = new PetIdCannotBeNegativeException(-5);

        assertThat(exception)
                .isInstanceOf(PetDomainException.class)
                .hasMessage("Pet domain exception occurred related to: [Pet id [-5] cannot be negative.]");
    }

    @Test
    void petNameCannotBeNullOrBlank_should_haveFixedMessage() {
        PetNameCannotBeNullOrBlankException exception = new PetNameCannotBeNullOrBlankException();

        assertThat(exception)
                .isInstanceOf(PetDomainException.class)
                .hasMessage("Pet domain exception occurred related to: [Pet name cannot be null or blank.]");
    }

    @Test
    void petNameTooLong_should_describeLengthAndMax() {
        PetNameTooLongException exception = new PetNameTooLongException(101);

        assertThat(exception)
                .isInstanceOf(PetDomainException.class)
                .hasMessage("Pet domain exception occurred related to: "
                        + "[Pet name length [101] exceeds the maximum of 100 characters.]");
    }

    @Test
    void petRangeAge_should_describeAgeAndRange() {
        PetRangeAgeException exception = new PetRangeAgeException(25);

        assertThat(exception)
                .isInstanceOf(PetDomainException.class)
                .hasMessage("Pet domain exception occurred related to: [Pet age [25] must be between 0 and 20.]");
    }

    @Test
    void petReferenceIdCannotBeNegative_should_describeId() {
        PetReferenceIdCannotBeNegativeException exception = new PetReferenceIdCannotBeNegativeException(-3);

        assertThat(exception)
                .isInstanceOf(PetDomainException.class)
                .hasMessage("Pet domain exception occurred related to: [Pet reference id [-3] cannot be negative.]");
    }
}
