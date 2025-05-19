package fr.iamdamba.admin4stream.enums;

public enum RoleEnum {
    SUBSCRIBER("subscriber"),
    MEMBER("member"),
    ADMIN("admin");

    private final String name;

    private RoleEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
