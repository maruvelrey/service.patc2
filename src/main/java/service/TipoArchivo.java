package service;

public enum TipoArchivo {
    JPG, JPEG, PNG, BMP;

    @Override
    public String toString() {
        return name();
    }
}
