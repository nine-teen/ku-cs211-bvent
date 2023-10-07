package cs211.project.cs211661project;

public enum Role {
    GUEST("guest"),
    AUTHOR("author"),
    ADMIN("admin");

    private final String label;

    Role(String label) {
        this.label = label;
    }

    public static Role roleOf(String label) {
        for (Role role : values())
            if (role.label.equals(label))
                return role;

        return null;
    }

    public String getLabel() {
        return label;
    }
}
