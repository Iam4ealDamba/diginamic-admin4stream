package fr.iamdamba.admin4stream.enums;

public enum RoleEnum {
    SUBSCRIBER("SUB"), 
    MEMBER("MEMBER"),
    ADMIN("ADMIN");

    private final String name;

    private RoleEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
