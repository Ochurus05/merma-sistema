
package sistema;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PruebaMermaTest {

    @Test
    public void validarCantidadMerma() {
        double cantidad = 5.0;
        assertTrue(cantidad > 0);
    }

    @Test
    public void rechazarCantidadNegativa() {
        double cantidad = -3.0;
        assertFalse(cantidad > 0);
    }

    @Test
    public void rechazarCantidadCero() {
        double cantidad = 0.0;
        assertFalse(cantidad > 0);
    }
}
