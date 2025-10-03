import tics.itess.domain.Chismoso;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChismosoTest {

    @Test
    void testConstructorAndGetters() {
        Chismoso chismoso = new Chismoso("Marta", "Docente", "marta@correo.com");
        assertEquals("Marta", chismoso.getNombre());
        assertEquals("Docente", chismoso.getTipoRelacion());
        assertEquals("marta@correo.com", chismoso.getCorreo());
    }

    @Test
    void testSetters() {
        Chismoso chismoso = new Chismoso("", "", "");
        chismoso.setNombre("Luis");
        chismoso.setTipoRelacion("Tutor");
        chismoso.setCorreo("luis@correo.com");
        assertEquals("Luis", chismoso.getNombre());
        assertEquals("Tutor", chismoso.getTipoRelacion());
        assertEquals("luis@correo.com", chismoso.getCorreo());
    }
}
