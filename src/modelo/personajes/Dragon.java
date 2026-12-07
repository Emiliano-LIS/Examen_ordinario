package modelo.personajes;

public class Dragon extends Enemigo {
    private int poderFuego;

    private static final int MINIMO_PODER_FUEGO = 0;
    private static final int MULTIPLICADOR_NIVEL = 2;

    public Dragon(String nombre, int vidaMaxima, int nivel, int dano,int poderFuego) {
        super(nombre, vidaMaxima, nivel, dano);
        setPoderFuego(poderFuego);
    }

    public void setPoderFuego(int poderFuego) {
        if (poderFuego < MINIMO_PODER_FUEGO) {
            throw new IllegalArgumentException("El poder de fuego debe ser mayor o igual a " + MINIMO_PODER_FUEGO);
        }
        this.poderFuego = poderFuego;
    }

    public int getPoderFuego() {
        return poderFuego;
    }

    @Override
    public int atacar(Combatiente combatiente) {
        if (!estaVivo()) {
            throw new IllegalStateException(getNombre() + " está eliminado y no puede atacar");
        }
        int dano = calcularAtaque();
        combatiente.recibirDano(dano);
        return dano;
    }

    @Override
    public int calcularAtaque() {
        return getDano() + poderFuego + MULTIPLICADOR_NIVEL * nivel;
    }
}