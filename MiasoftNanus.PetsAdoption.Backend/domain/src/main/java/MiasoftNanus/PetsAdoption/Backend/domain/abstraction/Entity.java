package MiasoftNanus.PetsAdoption.Backend.domain.abstraction;

import lombok.Data;

/**
 * This abstract class represents a generic entity with an identifier.
 * It serves as a base class for all entities in the domain model, providing a common structure
 * for managing entity identifiers.
 */
@Data
public abstract class Entity {
    protected final long id;
}
