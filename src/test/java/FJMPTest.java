import tics.itess.domain.FJMP;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class FJMPTest {

    @Test
    void testAgregarAlumnado() {
        FJMP fjmp = new FJMP(100, "Coordinador");
        fjmp.agregarAlumnado("Eden");
        List<String> evaluados = fjmp.getAlumnadoEvaluado();
        assertEquals(1, evaluados.size());
        assertEquals("Eden", evaluados.get(0));
    }

    @Test
    void testContarAlumnado() {
        FJMP fjmp = new FJMP(101, "Supervisor");
        fjmp.agregarAlumnado("Lucía");
        fjmp.agregarAlumnado("Carlos");
        assertEquals(2, fjmp.contarAlumnado());
    }
}
