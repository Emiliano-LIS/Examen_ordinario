package modelo.mundo;

import modelo.personajes.Personaje;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
    private String nombre;
    private final List<Personaje> miembros = new ArrayList<>();

    private static final int MAX_MIEMBROS = 3;

    public Equipo(String nombre) {
        setNombre(nombre);
    }

    public void setNombre(String nombre){
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El equipo debe tener nombre");
        }
        this.nombre = nombre;
    }

    public void agregar(Personaje personaje) {
        if (personaje == null) {
            throw new IllegalArgumentException("El personaje no puede ser nulo");
        }
        if (miembros.contains(personaje)) {
            return;
        }
        if (miembros.size() >= MAX_MIEMBROS) {
            throw new IllegalStateException("El equipo ya está lleno, no se puede agregar más miembros.");
        }
        Equipo anterior = personaje.getEquipo();
        if (anterior != null) anterior.quitar(personaje);

        miembros.add(personaje);
        personaje.setEquipo(this);
    }

    public void quitar(Personaje personaje) {
        if (miembros.remove(personaje)) {
            personaje.setEquipo(null);
        }
    }

    public void disolver() {
        for (Personaje p : miembros) {
            p.setEquipo(null);
        }
        miembros.clear();
    }

    public List<Personaje> getMiembros() {
        return List.copyOf(miembros);
    }
    public boolean estaLleno() {
        return miembros.size() >= MAX_MIEMBROS;
    }

    public String getNombre() {
        return nombre;
    }
}