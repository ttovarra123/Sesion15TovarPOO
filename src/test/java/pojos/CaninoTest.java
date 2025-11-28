package pojos;

import org.junit.Test;
import static org.junit.Assert.*;

public class CaninoTest {

    @Test
    public void constructorYGetters() {
        Canino c = new Canino(4, "Luna", "Labrador");
        assertEquals(4, c.getEdad());
        assertEquals("Luna", c.getNombreMaskota());
        assertEquals("Labrador", c.getRazaCanino());
    }

    @Test
    public void settersHerenciaYPropia() {
        Canino c = new Canino(0, "", "Otra");
        c.setEdad(6);
        c.setNombreMaskota("Max");
        c.setRazaCanino("Beagle");
        assertEquals(6, c.getEdad());
        assertEquals("Max", c.getNombreMaskota());
        assertEquals("Beagle", c.getRazaCanino());
    }
}
