package modelo.mundo;

import modelo.personajes.Guerrero;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EquipoTest {

    @Test
    public void rechazaCuartoMiembro(){
        Equipo equipo = new Equipo("equipo");
        equipo.agregar(crearGuerrero("uno"));
        equipo.agregar(crearGuerrero("dos"));
        equipo.agregar(crearGuerrero("tres"));

        assertThrows(IllegalStateException.class, () -> equipo.agregar(crearGuerrero("cuatro")));
        assertEquals(3, equipo.getMiembros().size());
    }

    @Test
    public void permiteCambioDeEquipo(){
        Equipo primero = new Equipo("primero");
        Equipo segundo = new Equipo("segundo");
        Guerrero guerrero = crearGuerrero("uno");
        primero.agregar(guerrero);

        segundo.agregar(guerrero);

        assertFalse(primero.getMiembros().contains(guerrero));
        assertTrue(segundo.getMiembros().contains(guerrero));
        assertEquals(segundo, guerrero.getEquipo());
    }

    @Test
    public void alDisolverseConservaPersonajes(){
        Equipo equipo = new Equipo("equipo");
        Guerrero guerrero = crearGuerrero("uno");
        equipo.agregar(guerrero);

        equipo.disolver();

        assertTrue(equipo.getMiembros().isEmpty());
        assertFalse(guerrero.tieneEquipo());
        assertTrue(guerrero.estaVivo());
    }

    private Guerrero crearGuerrero(String nombre){
        return new Guerrero(nombre, 100, 1, 10, 5);
    }
}
