package service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
public class PerfilTest {
    private Perfil perfil;

    @Before
    public void before() {
        perfil = new Perfil(TipoPerfil.USER, "Usuario del sistema, bienvenido");
    }

    @Test
    public void testToString() {
        String esperado = ("USER: Usuario del sistema, bienvenido");
        String obtenido = perfil.toString();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetTipoPerfil() {
        TipoPerfil esperado = TipoPerfil.USER;
        TipoPerfil obtenido = perfil.getTipoPerfil();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testSetTipoPerfil() {
        perfil.setTipoPerfil(TipoPerfil.USER);
        TipoPerfil esperado = TipoPerfil.USER;
        TipoPerfil obtenido = perfil.getTipoPerfil();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetDescripcion() {
        String esperado = "Usuario del sistema, bienvenido";
        String obtenido  = perfil.getD();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testSetDescripcion() {
        perfil.setD("Nuevo usuario, bienvenido");
        String esperado = "Nuevo usuario, bienvenido";
        String obtenido = perfil.getD();
        assertEquals( esperado, obtenido );
    }
}