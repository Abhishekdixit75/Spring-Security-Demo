package example.securitydemo2.Enums;

import java.util.Set;

public enum Roles {
    ADMIN(Set.of(Permissions.APP_WRITE, Permissions.APP_READ, Permissions.APP_DELETE)),
    USER(Set.of(Permissions.APP_READ));

    private final Set<Permissions> permissionsSet;

    public Set<Permissions> getPermissionsSet() {
        return permissionsSet;
    }

    Roles(Set<Permissions> permissionsSet) {
        this.permissionsSet = permissionsSet;
    }
}
