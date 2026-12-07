package modelo.personajes;

public class Guerrero extends Personaje {
    private int fuerza;

    private static final int MINIMO_FUERZA = 0;
    private static final int ADITIVO_FUERZA = 2;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int limite, int fuerza){
        super(nombre, vidaMaxima, nivel, limite);
        setFuerza(fuerza);
    }

    public void setFuerza(int fuerza){
        if (fuerza < MINIMO_FUERZA){
            throw new IllegalArgumentException("La fuerza debe de ser mayor a " + MINIMO_FUERZA);
        }
        this.fuerza = fuerza;
    }

    @Override
    public int atacar(Combatiente combatiente) {
        if(!estaVivo()){
            throw new IllegalStateException(this.getNombre() + " está eliminado y no puede interactuar");
        }

        int dano = calcularAtaque();
        combatiente.recibirDano(dano);
        return dano;
    }

    @Override
    public int atacar(Combatiente combatiente, int bonus) {
        if(!estaVivo()){
            throw new IllegalStateException(this.getNombre() + " está eliminado y no puede interactuar");
        }

        int dano = calcularAtaque()+bonus;
        combatiente.recibirDano(dano);
        return dano;
    }

    @Override
    public int calcularAtaque() {
        if(getArmaEquipada()!=null) {
            return (fuerza + ADITIVO_FUERZA) * nivel + (this.getArmaEquipada().getDanoBase());
        } else {
            return (fuerza + ADITIVO_FUERZA) * nivel;
        }
    }
}
