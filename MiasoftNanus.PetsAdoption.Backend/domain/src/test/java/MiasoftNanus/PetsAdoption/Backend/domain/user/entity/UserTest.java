package MiasoftNanus.PetsAdoption.Backend.domain.user.entity;

import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserEmailCannotBeNullException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserNameCannotBeNullOrBlankException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserNameTooLongException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserPhoneCannotBeNullException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject.Email;
import MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject.Phone;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserTest {

    private static final Email EMAIL = new Email("ana@mail.com");
    private static final Phone PHONE = new Phone("59171234567");

    @Test
    void create_should_returnUser_when_argumentsAreValid() {
        User user = User.create(1, "Ana", EMAIL, PHONE);

        assertThat(user.getId()).isEqualTo(1);
        assertThat(user.getName()).isEqualTo("Ana");
        assertThat(user.getEmail()).isEqualTo(EMAIL);
        assertThat(user.getPhone()).isEqualTo(PHONE);
    }

    @Test
    void create_should_acceptZeroId_when_idIsZero() {
        User user = User.create(0, "Ana", EMAIL, PHONE);

        assertThat(user.getId()).isZero();
    }

    @Test
    void create_should_acceptName_when_lengthIsMax() {
        String name = "a".repeat(User.NAME_MAX_LENGTH);

        User user = User.create(1, name, EMAIL, PHONE);

        assertThat(user.getName()).hasSize(100);
    }

    @Test
    void create_should_throwUserIdCannotBeNegative_when_idIsNegative() {
        assertThatThrownBy(() -> User.create(-1, "Ana", EMAIL, PHONE))
                .isInstanceOf(UserIdCannotBeNegativeException.class)
                .hasMessage("User domain exception occurred related to: [User id [-1] cannot be negative.]");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void create_should_throwUserNameCannotBeNullOrBlank_when_nameIsNullOrBlank(String name) {
        assertThatThrownBy(() -> User.create(1, name, EMAIL, PHONE))
                .isInstanceOf(UserNameCannotBeNullOrBlankException.class)
                .hasMessage("User domain exception occurred related to: [User name cannot be null or blank.]");
    }

    @Test
    void create_should_throwUserNameTooLong_when_nameExceedsMax() {
        String name = "a".repeat(User.NAME_MAX_LENGTH + 1);

        assertThatThrownBy(() -> User.create(1, name, EMAIL, PHONE))
                .isInstanceOf(UserNameTooLongException.class)
                .hasMessageContaining("[101]");
    }

    @Test
    void create_should_throwUserEmailCannotBeNull_when_emailIsNull() {
        assertThatThrownBy(() -> User.create(1, "Ana", null, PHONE))
                .isInstanceOf(UserEmailCannotBeNullException.class)
                .hasMessage("User domain exception occurred related to: [User email cannot be null.]");
    }

    @Test
    void create_should_throwUserPhoneCannotBeNull_when_phoneIsNull() {
        assertThatThrownBy(() -> User.create(1, "Ana", EMAIL, null))
                .isInstanceOf(UserPhoneCannotBeNullException.class)
                .hasMessage("User domain exception occurred related to: [User phone cannot be null.]");
    }

    @Test
    void equals_should_beTrue_when_sameIdDifferentAttributes() {
        User first = User.create(1, "Ana", EMAIL, PHONE);
        User second = User.create(1, "Luis", new Email("luis@mail.com"), new Phone("+59170000000"));

        boolean equal = first.equals(second);

        assertThat(equal).isTrue();
        assertThat(first).hasSameHashCodeAs(second);
    }
}
