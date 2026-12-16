package MiasoftNanus.PetsAdoption.Backend.domain.user.exception;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.DomainException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserExceptionsTest {

    private static final String PREFIX = "User domain exception occurred related to: ";

    @Test
    void userDomainException_should_wrapMessage() {
        UserDomainException exception = new UserDomainException("x");

        assertThat(exception)
                .isInstanceOf(DomainException.class)
                .hasMessage(PREFIX + "[x]");
    }

    @Test
    void userIdCannotBeNegative_should_describeId() {
        UserIdCannotBeNegativeException exception = new UserIdCannotBeNegativeException(-1);

        assertThat(exception)
                .isInstanceOf(UserDomainException.class)
                .hasMessage(PREFIX + "[User id [-1] cannot be negative.]");
    }

    @Test
    void userNameCannotBeNullOrBlank_should_haveFixedMessage() {
        UserNameCannotBeNullOrBlankException exception = new UserNameCannotBeNullOrBlankException();

        assertThat(exception)
                .isInstanceOf(UserDomainException.class)
                .hasMessage(PREFIX + "[User name cannot be null or blank.]");
    }

    @Test
    void userNameTooLong_should_describeLengthAndMax() {
        UserNameTooLongException exception = new UserNameTooLongException(101);

        assertThat(exception)
                .isInstanceOf(UserDomainException.class)
                .hasMessage(PREFIX + "[User name length [101] exceeds the maximum of 100 characters.]");
    }

    @Test
    void userEmailCannotBeNull_should_haveFixedMessage() {
        UserEmailCannotBeNullException exception = new UserEmailCannotBeNullException();

        assertThat(exception)
                .isInstanceOf(UserDomainException.class)
                .hasMessage(PREFIX + "[User email cannot be null.]");
    }

    @Test
    void userEmailFormat_should_describeEmail() {
        UserEmailFormatException exception = new UserEmailFormatException("bad");

        assertThat(exception)
                .isInstanceOf(UserDomainException.class)
                .hasMessage(PREFIX + "[The email address [bad] is not in a valid format.]");
    }

    @Test
    void userEmailTooLong_should_describeLengthAndMax() {
        UserEmailTooLongException exception = new UserEmailTooLongException(256);

        assertThat(exception)
                .isInstanceOf(UserDomainException.class)
                .hasMessage(PREFIX + "[User email length [256] exceeds the maximum of 255 characters.]");
    }

    @Test
    void userPhoneCannotBeNull_should_haveFixedMessage() {
        UserPhoneCannotBeNullException exception = new UserPhoneCannotBeNullException();

        assertThat(exception)
                .isInstanceOf(UserDomainException.class)
                .hasMessage(PREFIX + "[User phone cannot be null.]");
    }

    @Test
    void userPhoneNumberFormat_should_describePhone() {
        UserPhoneNumberFormatException exception = new UserPhoneNumberFormatException("12");

        assertThat(exception)
                .isInstanceOf(UserDomainException.class)
                .hasMessage(PREFIX + "[The phone number [12] is not in a valid format.]");
    }

    @Test
    void userReferenceIdCannotBeNegative_should_describeId() {
        UserReferenceIdCannotBeNegativeException exception = new UserReferenceIdCannotBeNegativeException(-4);

        assertThat(exception)
                .isInstanceOf(UserDomainException.class)
                .hasMessage(PREFIX + "[User reference id [-4] cannot be negative.]");
    }
}
