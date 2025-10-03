import tics.itess.domain.Usuarios;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsuariosTest {

    @Test
    void testConstructorAndGetters() {
        Usuarios usuario = new Usuarios("Carlos", "20231234");
        assertEquals("Carlos", usuario.getNombre());
        assertEquals("20231234", usuario.getNumeroControl());
    }

    @Test
    void testSetters() {
        Usuarios usuario = new Usuarios("", "");
        usuario.setNombre("Lucía");
        usuario.setNumeroControl("20239876");
        assertEquals("Lucía", usuario.getNombre());
        assertEquals("20239876", usuario.getNumeroControl());
    }
}
