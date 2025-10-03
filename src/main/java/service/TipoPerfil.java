package service;

public enum TipoPerfil {
    ADMIN, USER ;

    @Override
    public String toString() {
        return name();
    }
}
