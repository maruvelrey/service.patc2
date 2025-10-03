package service;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Telefono {

    private int codArea;
    private int num;

    public Telefono( int codArea, int num ) {
        this.codArea = codArea;
        this.num = num;
    }

    public String toString( String formato ) {
        return String.format( formato, codArea, num );
    }

    @Override
    public String toString() {
        return "(" + codArea + ") " + num;
    }

}
