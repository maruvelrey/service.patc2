package service;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Lugar {
    private String nombre;
    private String direccion;
    private Telefono telefono;


    public Lugar(String nombre, String direccion, Telefono telefono ) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " - " + direccion + " Tel: " + telefono;
    }
}
