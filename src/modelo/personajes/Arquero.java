package modelo.personajes;

public class Arquero extends Personaje {
    private int punteria;
    private int flechas;

    private static final int MINIMO_FLECHAS = 0;
    private static final int FLECHAS_POR_DEFECTO = 10;
    private static final int MINIMO_PUNTERIA = 1;
    private static final int GASTO_FLECHAS = 1;
    private static final int DANO_SIN_FLECHAS = 0;

    public Arquero(String nombre, int vidaMaxima, int nivel, int limite, int punteria, int flechas){
        super(nombre, vidaMaxima, nivel, limite);
        setPunteria(punteria);
        setFlechas(flechas);

    }

    public void setPunteria(int punteria){
        if(!estaVivo()){
            throw new IllegalStateException(this.getNombre() + " está eliminado y no puede interactuar");
        }

        if(punteria < MINIMO_PUNTERIA){
            throw new IllegalArgumentException("La punteria tiene que ser mayor a " + MINIMO_PUNTERIA);
        }
        this.punteria = punteria;
    }

    public void setFlechas(int flechas){
        if(!estaVivo()){
            throw new IllegalStateException(this.getNombre() + " está eliminado y no puede interactuar");
        }

        if (flechas < MINIMO_FLECHAS){
            throw new IllegalArgumentException("Las flechas tienen que ser más que " + MINIMO_FLECHAS);
        }
        this.flechas = flechas;
    }



    @Override
    public int atacar(Combatiente combatiente) {
        if(!estaVivo()){
            throw new IllegalStateException(this.getNombre() + " está eliminado y no puede interactuar");
        }

        if (this.flechas < GASTO_FLECHAS){
            combatiente.recibirDano(DANO_SIN_FLECHAS);
            return DANO_SIN_FLECHAS;
        }

        int dano = calcularAtaque();
        combatiente.recibirDano(dano);
        this.flechas-=GASTO_FLECHAS;
        return dano;
    }

    @Override
    public int atacar(Combatiente combatiente, int bonus) {
        if(!estaVivo()){
            throw new IllegalStateException(this.getNombre() + " está eliminado y no puede interactuar");
        }

        if (this.flechas < GASTO_FLECHAS){
            combatiente.recibirDano(DANO_SIN_FLECHAS);
            return DANO_SIN_FLECHAS;
        }

        int dano = calcularAtaque()+bonus;
        combatiente.recibirDano(dano);
        this.flechas-=GASTO_FLECHAS;
        return dano;
    }

    @Override
    public int calcularAtaque() {
        if(getArmaEquipada()!=null) {
            return punteria+nivel+(this.getArmaEquipada().getDanoBase());
        } else {
            return punteria+nivel;
        }
    }
}
