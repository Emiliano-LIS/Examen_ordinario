package app;

import modelo.personajes.Arquero;
import modelo.personajes.Guerrero;
import modelo.personajes.Jugador;
import modelo.personajes.Jugador.*;
import modelo.personajes.Mago;

public class Main {
    public static void main(String[] args){
        Arquero vergara = new Arquero("vergara", 100, 2, 2, 5, 10);
        Guerrero yo = new Guerrero("juanito alvarez", 100, 5, 5, 10);
        Mago patty = new Mago("patty", 100, 100, 5, 100, 2);

        System.out.println(yo.getVidaActual());

        vergara.atacar(yo);

        System.out.println(yo.getVidaActual());
    }
}
