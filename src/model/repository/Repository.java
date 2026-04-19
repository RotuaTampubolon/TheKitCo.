package model.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Generic, reusable in-memory repository for any entity that has an integer ID.
 *
 * <h3>Week 11 – Generics</h3>
 * <p>The type parameter {@code T extends Identifiable} means this single class
 * can manage {@code User}, {@code Gear}, {@code Rental}, or any future entity
 * without duplicating add/getAll/findById logic. The compiler enforces
 * type safety at the call site.</p>
 *
 * <p>Internal storage is still an {@link ArrayList} as required by the spec.
 * The caller receives an unmodifiable view via {@link #getAll()} so that the
 * internal list cannot be accidentally mutated from outside.</p>
 *
 * @param <T> the entity type; must implement {@link Identifiable}
 */
public class Repository<T extends Identifiable> {

    /** Backing store — ArrayList as required by spec. */
    private final ArrayList<T> items = new ArrayList<>();

    // ─────────────────────────── CRUD operations ───────────────────────────

    /**
     * Adds an entity to the repository.
     *
     * @param item entity to add (must not be null)
     */
    public void add(T item) {
        if (item == null) throw new IllegalArgumentException("Item must not be null.");
        items.add(item);
    }

    /**
     * Returns an unmodifiable view of all stored entities.
     *
     * @return read-only list; never null
     */
    public List<T> getAll() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Finds an entity by its unique integer ID.
     *
     * <p>Uses the {@link Identifiable#getId()} method — the only contract
     * this repository requires from its type parameter.</p>
     *
     * @param id the ID to search for
     * @return the matching entity, or {@code null} if not found
     */
    public T findById(int id) {
        for (T item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    /**
     * Removes an entity from the repository.
     *
     * @param item entity to remove
     * @return {@code true} if the entity was found and removed
     */
    public boolean remove(T item) {
        return items.remove(item);
    }

    /**
     * Returns the number of entities currently stored.
     *
     * @return entity count
     */
    public int size() {
        return items.size();
    }

    /**
     * Returns {@code true} if there are no stored entities.
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
