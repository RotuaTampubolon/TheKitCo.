package model;

import model.repository.Identifiable;

/**
 * Abstract base class for all users in the system.
 *
 * <p>Implements {@link Identifiable} so that instances can be stored in
 * a generic {@link model.repository.Repository Repository&lt;User&gt;}.</p>
 */
public abstract class User implements Identifiable {

    private static int idCounter = 1;

    private final int id;
    private String name;
    private String phone;

    protected User(String name, String phone) {
        this.id = idCounter++;
        this.name = name;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Returns the role label shown in CLI output.
     */
    public abstract String getRole();

    @Override
    public String toString() {
        return String.format("[%s #%d] %s (Phone: %s)", getRole(), id, name, phone);
    }
}
