package MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject;

import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserEmailFormatException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserEmailTooLongException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EmailTest {

    private static final String DOMAIN = "@example.com";

    @ParameterizedTest
    @ValueSource(strings = {"john.doe@mail.com", "user+tag@domain.org", "a_b-c@sub.domain.com", "x@my-site.io"})
    void constructor_should_keepValue_when_emailIsValid(String value) {
        Email email = new Email(value);

        assertThat(email.value()).isEqualTo(value);
    }

    @Test
    void constructor_should_acceptEmail_when_lengthIsMax() {
        String value = "a".repeat(Email.MAX_LENGTH - DOMAIN.length()) + DOMAIN;

        Email email = new Email(value);

        assertThat(email.value()).hasSize(255);
    }

    @Test
    void constructor_should_throwUserEmailFormat_when_emailIsNull() {
        assertThatThrownBy(() -> new Email(null))
                .isInstanceOf(UserEmailFormatException.class)
                .hasMessageContaining("[null]");
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "", " ", "plainaddress", "@domain.com", "user@", "user@domain", "a@..", "user@.com", "user@domain.",
            "user@domain.c", ".user@mail.com", "user.@mail.com", "us..er@mail.com", "user@mail..com",
            "user name@mail.com", "user@@mail.com", "user@mail,com"
    })
    void constructor_should_throwUserEmailFormat_when_emailIsInvalid(String value) {
        assertThatThrownBy(() -> new Email(value))
                .isInstanceOf(UserEmailFormatException.class)
                .hasMessageContaining("[" + value + "]");
    }

    @Test
    void constructor_should_throwUserEmailTooLong_when_lengthExceedsMax() {
        String value = "a".repeat(Email.MAX_LENGTH - DOMAIN.length() + 1) + DOMAIN;

        assertThatThrownBy(() -> new Email(value))
                .isInstanceOf(UserEmailTooLongException.class)
                .hasMessageContaining("[256]");
    }

    @Test
    void equals_should_beTrue_when_valuesAreEqual() {
        Email first = new Email("a@b.com");
        Email second = new Email("a@b.com");

        boolean equal = first.equals(second);

        assertThat(equal).isTrue();
        assertThat(first).hasSameHashCodeAs(second);
    }
}
