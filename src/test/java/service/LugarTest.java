package service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class LugarTest {

    private Telefono tel;
    private Lugar lugar;

    @Before
    public void before() {
        tel = new Telefono(502,1234);
        lugar = new Lugar("Guatemala","Zona 1",tel);
    }

    @Test
    public void testSetTelefono() {
        lugar.setTelefono(tel);
        Telefono esperado = tel;
        Telefono obtenido = lugar.getTelefono();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetTelefono() {
        Telefono esperado = tel;
        Telefono obtenido = lugar.getTelefono();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testToString() {
        String esperado = "Guatemala - Zona 1 Tel: (502) 1234";
        String obtenido = lugar.toString();
        assertEquals( esperado, obtenido );
    }

}