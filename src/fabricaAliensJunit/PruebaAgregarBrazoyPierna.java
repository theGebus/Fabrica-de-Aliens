
package fabricaAliensJunit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import fabricaAliens.Aliens;

public class PruebaAgregarBrazoyPierna {

    // Caso válido: agregar brazos
    @Test
    public void agregarBrazosCorrectamente() {
        Aliens alien = new Aliens(15, "Verde");

        assertTrue(alien.agregarBrazos(2));
        assertEquals(2, alien.getNumeroDeBrazos());
    }

    // Caso válido: agregar piernas
    @Test
    public void agregarPiernasCorrectamente() {
        Aliens alien = new Aliens(15, "Verde");

        assertTrue(alien.agregarPiernas(3));
        assertEquals(3, alien.getNumeroDePies());
    }

    // Caso límite: aceptar exactamente 10 extremidades
    @Test
    public void aceptarLimiteDeDiezExtremidades() {
        Aliens alien = new Aliens(15, "Verde");

        alien.agregarBrazos(6);

        assertTrue(alien.agregarPiernas(4));
        assertEquals(6, alien.getNumeroDeBrazos());
        assertEquals(4, alien.getNumeroDePies());
    }

    // Caso límite: rechazar más de 10 extremidades
    @Test
    public void rechazarMasDeDiezExtremidades() {
        Aliens alien = new Aliens(15, "Verde");

        alien.agregarBrazos(6);

        assertFalse(alien.agregarPiernas(5));
        assertEquals(6, alien.getNumeroDeBrazos());
        assertEquals(0, alien.getNumeroDePies());
    }

    // Caso combinado: agregar piernas y luego brazos
    @Test
    public void agregarPiernasYLuegoBrazos() {
        Aliens alien = new Aliens(15, "Verde");

        alien.agregarPiernas(4);

        assertTrue(alien.agregarBrazos(3));
        assertEquals(3, alien.getNumeroDeBrazos());
        assertEquals(4, alien.getNumeroDePies());
    }

    // Caso inválido: no aceptar cantidades negativas
    @Test
    public void rechazarCantidadNegativa() {
        Aliens alien = new Aliens(15, "Verde");

        assertFalse(alien.agregarBrazos(-2));
        assertFalse(alien.agregarPiernas(-3));

        assertEquals(0, alien.getNumeroDeBrazos());
        assertEquals(0, alien.getNumeroDePies());
    }
}
