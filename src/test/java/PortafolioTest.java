import tics.itess.domain.Portafolio;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PortafolioTest {

    @Test
    void testConstructorAndGetters() {
        Portafolio portafolio = new Portafolio(10, "Eden");
        assertEquals(10, portafolio.getId());
        assertEquals("Eden", portafolio.getAlumnado());
    }

    @Test
    void testSetters() {
        Portafolio portafolio = new Portafolio(0, "Lucía");
        portafolio.setId(20);
        portafolio.setAlumnado("Carlos");
        assertEquals(20, portafolio.getId());
        assertEquals("Carlos", portafolio.getAlumnado());
    }
}
