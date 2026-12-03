package modelo.personajes;

public class Mago extends Jugador {
    private int mana;
    private int manaActual;
    private int poderMagico;

    private static final int MANA_MINIMO = 0;
    private static final int MINIMO_PODER_MAGICO = 1;
    private static final int GASTO_MAGICO = 10;
    private static final int MINIMO_MANA = 0;

    public Mago(String nombre, int vidaMaxima, int nivel, int limite, int mana, int poderMagico){
        super(nombre, vidaMaxima, nivel, limite);
        setMana(mana);
        setPoderMagico(poderMagico);
    }

    public void setMana(int mana){
        if (mana < MANA_MINIMO){
            throw new IllegalArgumentException("El mana debe de ser mayor a " + MANA_MINIMO);
        }
        this.mana = mana;
    }

    public void setPoderMagico(int poderMagico){
        if (poderMagico < MINIMO_PODER_MAGICO){
            throw new IllegalArgumentException("El poder mágico debe de ser mayor a " + MINIMO_PODER_MAGICO);
        }
        this.poderMagico = poderMagico;
    }


    @Override
    public void atacar(Personaje personaje) {
        if(mana < GASTO_MAGICO){
            throw new IllegalCallerException("El mana no es suficiente, actualmente se tiene " + this.mana);
        }
        personaje.recibirDano(calcularAtaque());
        this.mana-=GASTO_MAGICO;
    }

    @Override
    public int calcularAtaque() {
        return (2*poderMagico)+nivel;
    }

    @Override
    public void eliminarPersonaje() {

    }
}
