package service;

import java.util.LinkedList;
import java.util.List;
import lombok.Setter;
import lombok.Getter;

@Setter
@Getter
public class Persona {
    private String nombre;
    private String apellidos;
    private List< Perfil > perfiles;
    private List< Lugar > lugaresFrecuentes;
    private Foto foto;

    public Persona( String nombre, String apellidos ) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.perfiles = new LinkedList<>();
        this.lugaresFrecuentes = new LinkedList<>();
    }

    public void addLugaresFrecuentes( Lugar lugar ) {
        lugaresFrecuentes.add( lugar );
    }

    public void addPerfil( Perfil perfil ) {
        perfiles.add( perfil );
    }

    @Override
    public String toString() {
        return nombre + " " + apellidos + " - Pefiles: " + perfiles + " - Lugares: " + lugaresFrecuentes;
    }
}
