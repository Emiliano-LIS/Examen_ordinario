package modelo.mundo;

import modelo.objetos.Arma;
import modelo.personajes.Guerrero;
import modelo.personajes.Orco;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MazmorraTest {

    @Test
    public void registraAtacanteObjetivoYDano(){
        Guerrero guerrero = new Guerrero("guerrero", 100, 2, 10, 5);
        Arma espada = new Arma("espada", 3, 10);
        guerrero.agregarInventario(espada);
        espada.usar(guerrero);

        Equipo equipo = new Equipo("equipo");
        equipo.agregar(guerrero);
        Mazmorra mazmorra = new Mazmorra("cueva", equipo, List.of(new Orco("orco", 100, 1, 10)));

        mazmorra.ejecutarRonda();

        RegistroCombate registro = mazmorra.getHistorial().get(0);
        assertEquals("guerrero", registro.getAtacante());
        assertEquals("orco", registro.getObjetivo());
        assertEquals(24, registro.getDano());
    }
}
