package modelo.mundo;

import modelo.objetos.Objeto;
import modelo.personajes.Combatiente;
import modelo.personajes.Enemigo;
import modelo.personajes.Personaje;

import java.util.ArrayList;
import java.util.List;

public class Mazmorra {
    private String nombre;
    private Equipo equipo;
    private List<Personaje> personajes;
    private List<Enemigo> enemigos;
    private final List<RegistroCombate> historial = new ArrayList<>();
    private final List<Objeto> suelo = new ArrayList<>();
    private int ronda = 0;
    private boolean terminada = false;

    public Mazmorra(String nombre, Equipo equipo, List<Enemigo> enemigos) {
        setNombre(nombre);
        setEquipo(equipo);
        setEnemigos(enemigos);
    }

    private void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("La mazmorra debe tener nombre");
        }
        this.nombre = nombre;
    }

    private void setEquipo(Equipo equipo) {
        if (equipo == null || equipo.getMiembros().isEmpty()) {
            throw new IllegalArgumentException("La mazmorra necesita un equipo con miembros");
        }
        this.equipo = equipo;
        this.personajes = new ArrayList<>(equipo.getMiembros());
    }

    private void setEnemigos(List<Enemigo> enemigos) {
        if (enemigos == null || enemigos.isEmpty()) {
            throw new IllegalArgumentException("La mazmorra necesita al menos un enemigo");
        }
        this.enemigos = new ArrayList<>(enemigos);
    }

    public void ejecutarRonda() {
        if (terminada) {
            throw new IllegalStateException("La mazmorra " + nombre + " ya terminó");
        }

        ronda++;

        for (Personaje personaje : personajes) {
            if (haTerminado()) break;
            if (personaje.estaVivo()) {
                Enemigo objetivo = primerEnemigoVivo();
                registrar(personaje, objetivo, personaje.atacar(objetivo));
            }
        }

        for (Enemigo enemigo : enemigos) {
            if (haTerminado()) break;
            if (enemigo.estaVivo()) {
                Personaje objetivo = primerPersonajeVivo();
                registrar(enemigo, objetivo, enemigo.atacar(objetivo));
                if (!objetivo.estaVivo()) {
                    suelo.addAll(objetivo.soltarObjetos());
                }
            }
        }

        if (haTerminado()) {
            equipo.disolver();
            terminada = true;
        }
    }

    public void simular() {
        while (!terminada) {
            ejecutarRonda();
        }
    }

    public boolean haTerminado() {
        return primerPersonajeVivo() == null || primerEnemigoVivo() == null;
    }

    private void registrar(Combatiente atacante, Combatiente objetivo, int dano) {
        historial.add(new RegistroCombate(ronda, atacante.getNombre(), objetivo.getNombre(), dano));
    }

    private Enemigo primerEnemigoVivo() {
        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) return enemigo;
        }
        return null;
    }

    private Personaje primerPersonajeVivo() {
        for (Personaje personaje : personajes) {
            if (personaje.estaVivo()) return personaje;
        }
        return null;
    }


    public List<RegistroCombate> getHistorial() {
        return List.copyOf(historial);
    }

    public List<Objeto> getSuelo() {
        return List.copyOf(suelo);
    }

    public List<Personaje> getSobrevivientes() {
        List<Personaje> vivos = new ArrayList<>();
        for (Personaje personaje : personajes) {
            if (personaje.estaVivo()) vivos.add(personaje);
        }
        return vivos;
    }

    public boolean getTerminada() {
        return terminada;
    }

    public int getRonda() {
        return ronda;
    }

    public String getNombre() {
        return nombre;
    }
}