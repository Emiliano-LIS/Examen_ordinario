package modelo.personajes;

public abstract class Jugador extends Personaje {
    private final Inventario inventario;

    Jugador(String nombre, int vidaMaxima, int nivel, int limite){
        super(nombre, vidaMaxima, nivel);
        this.inventario = new Inventario(limite);
    }

    public abstract int calcularAtaque();

    public abstract void eliminarPersonaje();
}
