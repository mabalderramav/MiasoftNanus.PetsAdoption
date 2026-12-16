package MiasoftNanus.PetsAdoption.Backend.domain.petType.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.DomainException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PetTypeExceptionsTest {

    @Test
    void petTypeDomainException_should_wrapMessage() {
        PetTypeDomainException exception = new PetTypeDomainException("x");

        assertThat(exception)
                .isInstanceOf(DomainException.class)
                .hasMessage("Pet type domain exception occurred related to: [x]");
    }

    @Test
    void petTypeIdCannotBeNegative_should_describeId() {
        PetTypeIdCannotBeNegativeException exception = new PetTypeIdCannotBeNegativeException(-1);

        assertThat(exception)
                .isInstanceOf(PetTypeDomainException.class)
                .hasMessage("Pet type domain exception occurred related to: [Pet type id [-1] cannot be negative.]");
    }

    @Test
    void petTypeNameCannotBeNullOrBlank_should_haveFixedMessage() {
        PetTypeNameCannotBeNullOrBlankException exception = new PetTypeNameCannotBeNullOrBlankException();

        assertThat(exception)
                .isInstanceOf(PetTypeDomainException.class)
                .hasMessage("Pet type domain exception occurred related to: [Pet type name cannot be null or blank.]");
    }

    @Test
    void petTypeNameTooLong_should_describeLengthAndMax() {
        PetTypeNameTooLongException exception = new PetTypeNameTooLongException(101);

        assertThat(exception)
                .isInstanceOf(PetTypeDomainException.class)
                .hasMessage("Pet type domain exception occurred related to: "
                        + "[Pet type name length [101] exceeds the maximum of 100 characters.]");
    }

    @Test
    void petTypeReferenceIdCannotBeNegative_should_describeId() {
        PetTypeReferenceIdCannotBeNegativeException exception = new PetTypeReferenceIdCannotBeNegativeException(-2);

        assertThat(exception)
                .isInstanceOf(PetTypeDomainException.class)
                .hasMessage("Pet type domain exception occurred related to: [Pet type reference id [-2] cannot be negative.]");
    }
}
