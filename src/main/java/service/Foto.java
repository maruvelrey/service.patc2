package service;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Foto {
    private String pathToFile;
    private TipoArchivo tipoArchivo;
    private float tamanyo;

    public Foto( String pathToFile, TipoArchivo tipoArchivo, float tamanyo ) {
        this.pathToFile = pathToFile;
        this.tipoArchivo = tipoArchivo;
        this.tamanyo = tamanyo;
    }

    @Override
    public String toString() {
        return "Foto(" + " " + pathToFile + '\'' + ", " + tipoArchivo + ", " + tamanyo + " MB )";
    }
}
