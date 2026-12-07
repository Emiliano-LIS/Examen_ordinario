package modelo.personajes;

public abstract class Enemigo extends Combatiente {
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

    public int getDano(){
        return dano;
    }

    @Override
    public int atacar(Combatiente combatiente) {
        int dano = calcularAtaque();
        combatiente.recibirDano(dano);
        return dano;
    }

    @Override
    public int calcularAtaque() {
        return dano;
    }
}
