package modelo.personajes;

public class Mago extends Personaje {
    private int mana;
    private int poderMagico;

    private static final int MANA_MINIMO = 0;
    private static final int MINIMO_PODER_MAGICO = 1;
    private static final int GASTO_MAGICO = 10;
    private static final int DANO_SIN_MANA = 0;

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
    public int atacar(Combatiente combatiente) {
        if(!estaVivo()){
            throw new IllegalStateException(this.getNombre() + " está eliminado y no puede interactuar");
        }

        if(mana < GASTO_MAGICO){
            combatiente.recibirDano(DANO_SIN_MANA);
            return DANO_SIN_MANA;
        }
        int dano = calcularAtaque();
        combatiente.recibirDano(dano);
        this.mana-=GASTO_MAGICO;
        return dano;
    }

    @Override
    public int atacar(Combatiente combatiente, int bonus) {
        if(!estaVivo()){
            throw new IllegalStateException(this.getNombre() + " está eliminado y no puede interactuar");
        }

        if(mana < GASTO_MAGICO){
            combatiente.recibirDano(DANO_SIN_MANA);
            return DANO_SIN_MANA;
        }
        int dano = calcularAtaque()+bonus;
        combatiente.recibirDano(dano);
        this.mana-=GASTO_MAGICO;
        return dano;
    }

    @Override
    public int calcularAtaque() {
        if(getArmaEquipada()!=null) {
            return (2*poderMagico)+nivel+(this.getArmaEquipada().getDanoBase());
        } else {
            return (2*poderMagico)+nivel;
        }
    }
}
