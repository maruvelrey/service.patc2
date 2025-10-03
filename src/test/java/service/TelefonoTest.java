package service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TelefonoTest {
    private Telefono tel;


    @Before
    public void before() {
        tel = new Telefono( 502,1234 );
    }

    @Test
    public void testSetCodArea() {
        tel.setCodArea(502);
        int esperado = 502;
        int obtenido = tel.getCodArea();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetCodArea() {
        int esperado = 0;
        int obtenido = tel.getCodArea();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testSetNum() {
        tel.setNum(1234);
        int esperado = 1234;
        int obtenido = tel.getNum();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetNum() {
        int esperado = 0;
        int obtenido = tel.getNum();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testToString() {
        String esperado = ("(502) 1234");
        String obtenido = tel.toString();
        assertEquals( esperado, obtenido );
    }


}