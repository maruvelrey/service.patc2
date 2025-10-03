package service;

import org.junit.Before;
import org.junit.Test;

import java.util.LinkedList;
import java.util.List;

import static org.junit.Assert.*;

public class PersonaTest {
    private Persona persona;
    private Lugar lugar;
    private Perfil perfil;
    private List< Perfil > list;
    private List< Lugar > lf;

    @Before
    public void before() {
        persona = new Persona("Franco", "Colapinto" );
        lugar = new Lugar( "Guatemala ", "Zona 1", new Telefono( 502,1234 ) );
        perfil = new Perfil( TipoPerfil.USER, "Usuario regular");
        list = new LinkedList<>();
        lf = new LinkedList<>();
    }

    @Test
    public void testAddLugaresFrecuentes() {
        persona.addLugaresFrecuentes( lugar );

        Lugar esperado = lugar;
        Lugar obtenido = persona.getLugaresFrecuentes().get( 0 );
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testAddPerfil() {
        persona.addPerfil( perfil );

        Perfil esperado = perfil;
        Perfil obtenido = persona.getPerfiles().get(0);
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testToString() {
        String esperado = "Franco Colapinto - Pefiles: [] - Lugares: []";
        String obtenido = persona.toString();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetNombre() {
        String esperado = "Franco";
        String obtenido = persona.getNombre();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testSetNombre() {
        persona.setNombre( "Franco" );
        String esperado = "Franco";
        String obtenido = persona.getNombre();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetApellidos() {
        String esperado = "Colapinto";
        String obtenido = persona.getApellidos();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testSetApellidos() {
        persona.setApellidos( "Colapinto" );
        String esperado = "Colapinto";
        String obtenido = persona.getApellidos();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testSetPerfiles() {
        list.add( perfil );
        persona.setPerfiles( list );

        Perfil esperado = perfil;
        Perfil obtenido = persona.getPerfiles().get(0);
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testSetLugaresFrecuentes() {
        lf.add( lugar );
        persona.setLugaresFrecuentes( lf );

        Lugar esperado = lugar;
        Lugar obtenido = persona.getLugaresFrecuentes().get(0);
        assertEquals( esperado, obtenido );
    }
}