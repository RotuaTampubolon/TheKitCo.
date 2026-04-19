package model.repository;

/**
 * Functional interface that marks any entity as having a unique integer ID.
 *
 * <p>Every entity managed by {@link Repository} must implement this interface
 * so the repository can call {@code getId()} without knowing the concrete type.
 * This is the <em>type-bound contract</em> used by the generic repository:
 * {@code Repository<T extends Identifiable>}.</p>
 *
 * <p>Because it has exactly one abstract method, it is also a valid
 * {@code @FunctionalInterface}.</p>
 */
@FunctionalInterface
public interface Identifiable {

    /**
     * Returns the unique identifier for this entity.
     *
     * @return entity ID (positive integer)
     */
    int getId();
}
