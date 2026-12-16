package MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject;

import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserPhoneNumberFormatException;

import java.util.regex.Pattern;

/**
 * Value object representing a phone number: an optional leading {@code +} followed by 10 to 15 digits.
 *
 * @param value the phone number.
 */
public record Phone(String value) {

    private static final Pattern PATTERN = Pattern.compile("\\+?\\d{10,15}");

    /**
     * Validates the phone number.
     *
     * @throws UserPhoneNumberFormatException if the value is null or not a valid phone number.
     */
    public Phone {
        if (value == null || !PATTERN.matcher(value).matches()) {
            throw new UserPhoneNumberFormatException(value);
        }
    }
}
