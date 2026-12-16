package MiasoftNanus.PetsAdoption.Backend.domain.user.entity;

import MiasoftNanus.PetsAdoption.Backend.domain.abstraction.Entity;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserEmailCannotBeNullException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserIdCannotBeNegativeException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserNameCannotBeNullOrBlankException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserNameTooLongException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.exception.UserPhoneCannotBeNullException;
import MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject.Email;
import MiasoftNanus.PetsAdoption.Backend.domain.user.valueObject.Phone;
import lombok.Getter;
import lombok.ToString;

/**
 * Represents a user entity in the adoption system.
 * This class extends the generic Entity class and adds specific attributes related to users.
 */
@Getter
@ToString(callSuper = true)
public class User extends Entity {

    /**
     * Maximum number of characters allowed for the user name.
     */
    public static final int NAME_MAX_LENGTH = 100;

    private final String name;
    private final Email email;
    private final Phone phone;

    private User(final long id, final String name, final Email email, final Phone phone) {
        super(id);
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    /**
     * Static factory method to create a new instance of User.
     * Validates the input parameters before creating the object.
     *
     * @param id    the unique identifier of the user.
     * @param name  the name of the user.
     * @param email the email address of the user.
     * @param phone the phone number of the user.
     * @return a new instance of User.
     * @throws UserIdCannotBeNegativeException      if the id is negative.
     * @throws UserNameCannotBeNullOrBlankException if the name is null or blank.
     * @throws UserNameTooLongException             if the name exceeds {@link #NAME_MAX_LENGTH} characters.
     * @throws UserEmailCannotBeNullException       if the email is null.
     * @throws UserPhoneCannotBeNullException       if the phone is null.
     */
    public static User create(final long id, final String name, final Email email, final Phone phone) {
        if (id < 0) {
            throw new UserIdCannotBeNegativeException(id);
        }

        if (name == null || name.isBlank()) {
            throw new UserNameCannotBeNullOrBlankException();
        }

        if (name.length() > NAME_MAX_LENGTH) {
            throw new UserNameTooLongException(name.length());
        }

        if (email == null) {
            throw new UserEmailCannotBeNullException();
        }

        if (phone == null) {
            throw new UserPhoneCannotBeNullException();
        }

        return new User(id, name, email, phone);
    }
}
