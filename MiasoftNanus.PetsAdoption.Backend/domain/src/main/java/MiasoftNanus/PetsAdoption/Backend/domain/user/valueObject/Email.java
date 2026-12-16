package MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject;

import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserEmailFormatException;

/**
 * Value object representing an email address.
 */
public record Email(String value) {
    public Email {
        if (value == null || !value.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new UserEmailFormatException(value);
        }
    }
}
