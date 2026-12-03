package modelo.personajes;

public class Enemigo extends Personaje {
    private int dano;

    private static final int DANO_MINIMO = 0;

    protected Enemigo(String nombre, int vidaMaxima, int nivel, int dano){
        super(nombre, vidaMaxima, nivel);
        setDano(dano);
    }

    public void setDano(int dano){
        if (dano < DANO_MINIMO){
            throw new IllegalArgumentException("El dano tiene que ser mayor a " + DANO_MINIMO);
        }
        this.dano = dano;
    }

    @Override
    public void atacar(Personaje personaje) {
        personaje.recibirDano(calcularAtaque());
    }

    @Override
    public int calcularAtaque() {
        return dano;
    }

    @Override
    public void eliminarPersonaje() {

    }

}
