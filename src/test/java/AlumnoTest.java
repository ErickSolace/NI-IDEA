import tics.itess.domain.Alumno;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AlumnoTest {

    @Test
    void testConstructorAndGetters() {
        Alumno alumno = new Alumno(1, "Eden", "Intermedio");
        assertEquals(1, alumno.getId());
        assertEquals("Eden", alumno.getNombre());
        assertEquals("Intermedio", alumno.getNivel());
    }

    @Test
    void testSetters() {
        Alumno alumno = new Alumno(0, "", "");
        alumno.setId(2);
        alumno.setNombre("Lucía");
        alumno.setNivel("Avanzado");
        assertEquals(2, alumno.getId());
        assertEquals("Lucía", alumno.getNombre());
        assertEquals("Avanzado", alumno.getNivel());
    }
}