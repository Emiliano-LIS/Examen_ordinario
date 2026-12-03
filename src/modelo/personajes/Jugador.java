package modelo.personajes;

public abstract class Jugador extends Personaje {
    private final Inventario inventario;

    Jugador(String nombre, int vidaMaxima, int nivel, int limite){
        super(nombre, vidaMaxima, nivel);
        this.inventario = new Inventario(limite);
    }

    @Override
    public void atacar(Personaje personaje) {
        if(calcularAtaque() > 0){
            personaje.recibirDano(calcularAtaque());
        }
    }

    public abstract int calcularAtaque();

    public abstract void eliminarPersonaje();
}
