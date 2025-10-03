import tics.itess.domain.Logros;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LogrosTest {

    @Test
    void testConstructorAndGetters() {
        Logros logro = new Logros(1, "Académico", "Primer lugar");
        assertEquals(1, logro.getId());
        assertEquals("Académico", logro.getCategoria());
        assertEquals("Primer lugar", logro.getDescripcion());
    }

    @Test
    void testSetters() {
        Logros logro = new Logros(0, "", "");
        logro.setId(2);
        logro.setCategoria("Deportivo");
        logro.setDescripcion("Medalla de oro");
        assertEquals(2, logro.getId());
        assertEquals("Deportivo", logro.getCategoria());
        assertEquals("Medalla de oro", logro.getDescripcion());
    }
}
