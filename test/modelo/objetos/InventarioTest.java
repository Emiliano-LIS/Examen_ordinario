package modelo.objetos;

import modelo.mundo.Equipo;
import modelo.mundo.Mazmorra;
import modelo.personajes.Guerrero;
import modelo.personajes.Orco;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InventarioTest {

    @Test
    public void rechazaObjetoQueExcedeCapacidad(){
        Inventario inventario = new Inventario(5);
        inventario.addObjeto(new Arma("espada", 3, 10));

        assertThrows(IllegalArgumentException.class, () -> inventario.addObjeto(new Arma("hacha", 4, 12)));
        assertEquals(3, inventario.getPesoActual());
    }

    @Test
    public void alEliminarPersonajeSusObjetosPasanAlSuelo(){
        Guerrero guerrero = new Guerrero("guerrero", 10, 1, 10, 5);
        Arma espada = new Arma("espada", 3, 10);
        Pocion pocion = new Pocion("pocion", 1, 30);
        guerrero.agregarInventario(espada);
        guerrero.agregarInventario(pocion);
        espada.usar(guerrero);

        Equipo equipo = new Equipo("equipo");
        equipo.agregar(guerrero);
        Mazmorra mazmorra = new Mazmorra("cueva", equipo, List.of(new Orco("orco", 100, 1, 50)));

        mazmorra.ejecutarRonda();

        assertTrue(mazmorra.getSuelo().contains(espada));
        assertTrue(mazmorra.getSuelo().contains(pocion));
    }
}
