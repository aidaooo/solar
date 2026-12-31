public abstract class User {
    // Attributes
    private String role;
    protected SystemData data;

    // constructor
    public User(String role, SystemData data) {

        if (data == null) {
            throw new IllegalArgumentException(
                "System data cannot be null."
            );
        }
        this.role = role;
        this.data = data;
    }

    // accessors
    public String getRole() {
        return role;
    }

    public SystemData getData() {
        return data;
    }

    // abstract method
    public abstract void performAction();
}
