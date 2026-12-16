package MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject;

import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserPhoneNumberFormatException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PhoneTest {

    @ParameterizedTest
    @ValueSource(strings = {"1234567890", "123456789012345", "+59171234567"})
    void constructor_should_keepValue_when_phoneIsValid(String value) {
        Phone phone = new Phone(value);

        assertThat(phone.value()).isEqualTo(value);
    }

    @Test
    void constructor_should_throwUserPhoneNumberFormat_when_phoneIsNull() {
        assertThatThrownBy(() -> new Phone(null))
                .isInstanceOf(UserPhoneNumberFormatException.class)
                .hasMessageContaining("[null]");
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "", "123456789", "1234567890123456", "+", "++1234567890", "591-7123-4567", "591 71234567",
            "abcdefghij", "1234567890+"
    })
    void constructor_should_throwUserPhoneNumberFormat_when_phoneIsInvalid(String value) {
        assertThatThrownBy(() -> new Phone(value))
                .isInstanceOf(UserPhoneNumberFormatException.class)
                .hasMessageContaining("[" + value + "]");
    }

    @Test
    void equals_should_beTrue_when_valuesAreEqual() {
        Phone first = new Phone("59171234567");
        Phone second = new Phone("59171234567");

        boolean equal = first.equals(second);

        assertThat(equal).isTrue();
        assertThat(first).hasSameHashCodeAs(second);
    }
}
