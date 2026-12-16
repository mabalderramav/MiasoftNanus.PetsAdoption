package MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject;

import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserEmailFormatException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserEmailTooLongException;

import java.util.regex.Pattern;

/**
 * Value object representing an email address.
 * <p>
 * A valid email has at most {@link #MAX_LENGTH} characters, a local part and a domain without leading,
 * trailing or consecutive dots, and a top-level domain of at least two letters.
 *
 * @param value the email address.
 */
public record Email(String value) {

    /**
     * Maximum number of characters allowed for an email address.
     */
    public static final int MAX_LENGTH = 255;

    private static final Pattern PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_-]+(\\.[A-Za-z0-9+_-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$");

    /**
     * Validates the email address.
     *
     * @throws UserEmailFormatException  if the value is null or not a valid email address.
     * @throws UserEmailTooLongException if the value exceeds {@link #MAX_LENGTH} characters.
     */
    public Email {
        if (value == null) {
            throw new UserEmailFormatException(null);
        }
        if (value.length() > MAX_LENGTH) {
            throw new UserEmailTooLongException(value.length());
        }
        if (!PATTERN.matcher(value).matches()) {
            throw new UserEmailFormatException(value);
        }
    }
}
