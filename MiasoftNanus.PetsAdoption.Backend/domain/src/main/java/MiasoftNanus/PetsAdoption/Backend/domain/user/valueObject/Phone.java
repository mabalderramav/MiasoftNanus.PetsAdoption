package MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject;

import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserPhoneNumberFormatException;

/**
 * Value object representing a phone number.
 */
public record Phone(String value) {
    public Phone {
        if (value == null || !value.matches("\\+?\\d{10,15}")) {
            throw new UserPhoneNumberFormatException(value);
        }
    }
}
