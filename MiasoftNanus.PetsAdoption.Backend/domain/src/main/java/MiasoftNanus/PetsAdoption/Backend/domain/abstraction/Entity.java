package MiasoftNanus.PetsAdoption.Backend.domain.abstraction;

import lombok.Getter;
import lombok.ToString;

import java.util.Objects;

/**
 * This abstract class represents a generic entity with an identifier.
 * It serves as a base class for all entities in the domain model, providing a common structure
 * for managing entity identifiers.
 * <p>
 * Entities are compared by identity: two entities are equal when they are of the same concrete type
 * and have the same identifier, regardless of their other attributes.
 */
@Getter
@ToString
public abstract class Entity {
    protected final long id;

    /**
     * Constructs a new Entity with the specified identifier.
     *
     * @param id the unique identifier of the entity.
     */
    protected Entity(final long id) {
        this.id = id;
    }

    /**
     * Two entities are equal when they have the same concrete type and the same identifier.
     *
     * @param o the object to compare with.
     * @return {@code true} if both entities have the same type and identifier.
     */
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return id == ((Entity) o).id;
    }

    /**
     * Computes the hash code from the concrete type and the identifier.
     *
     * @return the hash code of the entity.
     */
    @Override
    public final int hashCode() {
        return Objects.hash(getClass(), id);
    }
}
