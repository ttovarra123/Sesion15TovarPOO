package pojos;

import org.junit.Test;
import static org.junit.Assert.*;

public class GatoTest {

    @Test
    public void constructorYGetters() {
        Gato g = new Gato(3, "Michi", "Whiskas");
        assertEquals(3, g.getEdad());
        assertEquals("Michi", g.getNombreMaskota());
        assertEquals("Whiskas", g.getAlimento());
    }

    @Test
    public void settersHerenciaYPropia() {
        Gato g = new Gato(0, "", "Nada");
        g.setEdad(2);
        g.setNombreMaskota("Neko");
        g.setAlimento("Pescado");
        assertEquals(2, g.getEdad());
        assertEquals("Neko", g.getNombreMaskota());
        assertEquals("Pescado", g.getAlimento());
    }
}
