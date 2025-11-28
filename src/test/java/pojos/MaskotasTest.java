package pojos;

import org.junit.Test;
import static org.junit.Assert.*;

public class MaskotasTest {

    @Test
    public void constructorYGetters() {
        Maskotas m = new Maskotas(5, "Fido");
        assertEquals(5, m.getEdad());
        assertEquals("Fido", m.getNombreMaskota());
    }

    @Test
    public void setters() {
        Maskotas m = new Maskotas(1, "X");
        m.setEdad(7);
        m.setNombreMaskota("Rex");
        assertEquals(7, m.getEdad());
        assertEquals("Rex", m.getNombreMaskota());
    }
}
