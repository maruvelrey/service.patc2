package service;

import lombok.Setter;
import lombok.Getter;

@Setter
@Getter
public class Perfil {
    private TipoPerfil tipoPerfil;
    private String d;

    public Perfil( TipoPerfil tipoPerfil, String d ) {
        this.tipoPerfil = tipoPerfil;
        this.d = d;
    }

    @Override
    public String toString() {
        return tipoPerfil + ": " + d;
    }
}
