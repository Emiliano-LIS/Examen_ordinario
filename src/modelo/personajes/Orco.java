package modelo.personajes;

public class Orco extends Enemigo {

    public Orco(String nombre, int vidaMaxima, int nivel, int dano) {
        super(nombre, vidaMaxima, nivel, dano);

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
        return getDano() * nivel;
    }
}
