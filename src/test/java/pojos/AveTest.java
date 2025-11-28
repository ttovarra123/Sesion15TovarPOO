package pojos;

import org.junit.Test;
import static org.junit.Assert.*;

public class AveTest {

    @Test
    public void constructorYGetters() {
        Ave a = new Ave(2, "Tweety", "Amarillo");
        assertEquals(2, a.getEdad());
        assertEquals("Tweety", a.getNombreMaskota());
        assertEquals("Amarillo", a.getColor());
    }

    @Test
    public void settersHerenciaYPropia() {
        Ave a = new Ave(0, "", "Blanco");
        a.setEdad(3);
        a.setNombreMaskota("Piolin");
        a.setColor("Azul");
        assertEquals(3, a.getEdad());
        assertEquals("Piolin", a.getNombreMaskota());
        assertEquals("Azul", a.getColor());
    }
}
