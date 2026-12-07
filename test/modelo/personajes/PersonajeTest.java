package modelo.personajes;

import modelo.objetos.Arma;
import modelo.objetos.Pocion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PersonajeTest {

    @Test
    public void guerreroAtaca(){
        Guerrero guerrero = new Guerrero("guerrero", 100, 2, 10, 5);
        equipar(guerrero);
        Orco orco = new Orco("orco", 100, 1, 10);

        assertEquals(24, guerrero.atacar(orco));
        assertEquals(76, orco.getVidaActual());
    }

    @Test
    public void magoAtacaYSinManaNoHaceDano(){
        Mago mago = new Mago("mago", 100, 2, 10, 10, 8);
        equipar(mago);
        Orco orco = new Orco("orco", 100, 1, 10);

        assertEquals(28, mago.atacar(orco));
        assertEquals(0, mago.atacar(orco));
        assertEquals(72, orco.getVidaActual());
    }

    @Test
    public void arqueroAtacaYSinFlechasNoHaceDano(){
        Arquero arquero = new Arquero("arquero", 100, 2, 10, 8, 1);
        equipar(arquero);
        Orco orco = new Orco("orco", 100, 1, 10);

        assertEquals(20, arquero.atacar(orco));
        assertEquals(0, arquero.atacar(orco));
        assertEquals(80, orco.getVidaActual());
    }

    @Test
    public void recibirDanoNoDejaVidaNegativa(){
        Guerrero guerrero = new Guerrero("guerrero", 100, 1, 10, 5);

        guerrero.recibirDano(500);

        assertEquals(0, guerrero.getVidaActual());
    }

    @Test
    public void pocionNoExcedeVidaMaximaYSeConsume(){
        Guerrero guerrero = new Guerrero("guerrero", 100, 1, 10, 5);
        Pocion pocion = new Pocion("pocion", 1, 50);
        guerrero.agregarInventario(pocion);
        guerrero.recibirDano(10);

        pocion.usar(guerrero);

        assertEquals(100, guerrero.getVidaActual());
        assertThrows(IllegalArgumentException.class, () -> guerrero.quitarInventario(pocion));
    }

    private void equipar(Personaje personaje){
        Arma arma = new Arma("arma", 1, 10);
        personaje.agregarInventario(arma);
        arma.usar(personaje);
    }
}
