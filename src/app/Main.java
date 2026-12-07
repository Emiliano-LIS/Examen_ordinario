package app;

import modelo.mundo.Equipo;
import modelo.mundo.Mazmorra;
import modelo.mundo.RegistroCombate;
import modelo.objetos.Arma;
import modelo.objetos.Objeto;
import modelo.objetos.Pocion;
import modelo.personajes.Arquero;
import modelo.personajes.Dragon;
import modelo.personajes.Guerrero;
import modelo.personajes.Mago;
import modelo.personajes.Orco;
import modelo.personajes.Personaje;

import java.util.List;

public class Main {
    static void main(String[] args){
        // punto uno:
        /*
        * Cree un Guerrero, un Mago y un Arquero,
        * cada uno con su inventario y al menos un Arma
        * y dos Pocion repartidas entre ellos,
        * e intente exceder la capacidad de un inventario
        * (capturando la excepción).
         */
        Guerrero juanito = new Guerrero("juanito alvarez", 60, 2, 5, 5);
        Mago carlos = new Mago("carlos", 80, 2, 5, 100, 8);
        Arquero pedro = new Arquero("pedro", 80, 2, 5, 8, 10);

        Arma espada = new Arma("espada", 3, 10);
        Arma baston = new Arma("baston", 2, 5);
        Arma arco = new Arma("arco", 2, 8);
        Pocion pocionMenor = new Pocion("pocion menor", 1, 30);
        Pocion pocionMayor = new Pocion("pocion mayor", 1, 50);
        Pocion pocionCarlos = new Pocion("pocion de carlos", 1, 30);

        juanito.agregarInventario(espada);
        juanito.agregarInventario(pocionMenor);
        juanito.agregarInventario(pocionMayor);
        carlos.agregarInventario(baston);
        carlos.agregarInventario(pocionCarlos);
        pedro.agregarInventario(arco);

        espada.usar(juanito);
        baston.usar(carlos);
        arco.usar(pedro);

        System.out.println("Se crearon " + juanito.getNombre() + ", " + carlos.getNombre() + " y " + pedro.getNombre());

        try {
            juanito.agregarInventario(new Arma("hacha", 4, 12));
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        }

        // punto dos:
        /*
         * Forme un equipo con los tres,
         * intente agregar un cuarto personaje (excepción)
         * y cree una mazmorra con un Orco y un Dragón.
         */

        Equipo equipo = new Equipo("Los ordinarios");
        equipo.agregar(juanito);
        equipo.agregar(carlos);
        equipo.agregar(pedro);

        try {
            equipo.agregar(new Guerrero("cuarto", 50, 1, 5, 5));
        } catch (IllegalStateException e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        }

        Orco orco = new Orco("orco", 80, 2, 10);
        Dragon dragon = new Dragon("dragon", 150, 3, 15, 10);
        Mazmorra mazmorra = new Mazmorra("La cueva", equipo, List.of(orco, dragon));

        // punto tres:
        /*
         * Simule la mazmorra por rondas hasta que termine,
         * usando una poción durante el combate.
         * Al menos un personaje debe ser eliminado,
         * y el programa mostrará que sus objetos cayeron al suelo
         * y que su inventario ya no existe.
         */
        List<Personaje> personajes = equipo.getMiembros();

        while (!mazmorra.getTerminada()) {
            mazmorra.ejecutarRonda();
            System.out.println("Ronda " + mazmorra.getRonda());
            for (Personaje personaje : personajes) {
                System.out.println("  " + personaje.getNombre() + ": " + personaje.getVidaActual() + " de vida");
            }
            System.out.println("  " + orco.getNombre() + ": " + orco.getVidaActual() + " de vida");
            System.out.println("  " + dragon.getNombre() + ": " + dragon.getVidaActual() + " de vida");

            if (mazmorra.getRonda() == 1) {
                pocionMenor.usar(juanito);
                System.out.println(juanito.getNombre() + " uso " + pocionMenor.getNombre() + " y ahora tiene " + juanito.getVidaActual() + " de vida");
            }
        }

        for (Personaje personaje : personajes) {
            if (!personaje.estaVivo()) {
                System.out.println(personaje.getNombre() + " fue eliminado");
            }
        }

        System.out.println("Objetos en el suelo:");
        for (Objeto objeto : mazmorra.getSuelo()) {
            System.out.println("  " + objeto.getNombre());
        }

        // punto cuatro:
        /*
         * Al terminar, muestre que el equipo se disolvió
         * y que los personajes sobrevivientes siguen existiendo
         * (pasándolos a un equipo nuevo),
         * e imprima el historial completo de combates.
         */
        Equipo nuevoEquipo = new Equipo("Los sobrevivientes");
        for (Personaje personaje : mazmorra.getSobrevivientes()) {
            nuevoEquipo.agregar(personaje);
            System.out.println(personaje.getNombre() + " sigue existiendo y ahora esta en " + nuevoEquipo.getNombre());
        }

        System.out.println("\n=== Historial de combates ===");
        for (RegistroCombate registro : mazmorra.getHistorial()) {
            System.out.println(registro);
        }
    }
}
