package service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class FotoTest {

    private Foto foto;

    @Before
    public void before() {
        foto = new Foto("imagen.jpg",TipoArchivo.JPG,3.5f);
    }

    @Test
    public void testToString() {
        String esperado = "Foto( imagen.jpg', JPG, 3.5 MB )";
        String obtenido = foto.toString();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetPathToFile() {
        String esperado = "imagen.jpg";
        String obtenido = foto.getPathToFile();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void tesSetPathToFile() {
        foto.setPathToFile("imagen.jpg");
        String esperado = "imagen.jpg";
        String obtenido = foto.getPathToFile();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetTipoArchivo() {
        TipoArchivo esperado = TipoArchivo.JPG;
        TipoArchivo obtenido = foto.getTipoArchivo();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testSetTipoArchivo() {
        foto.setTipoArchivo(TipoArchivo.JPG);
        TipoArchivo esperado = TipoArchivo.JPG;
        TipoArchivo obtenido = foto.getTipoArchivo();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetTamanyo() {
        float esperado = 3.5f;
        float obtenido = foto.getTamanyo();
        assertEquals( esperado, obtenido, 0.001f );
    }

    @Test
    public void testSetTamanyo() {
        foto.setTamanyo(3.5f);
        float esperado = 3.5f;
        float obtenido = foto.getTamanyo();
        assertEquals( esperado, obtenido, 0.001f );
    }
}