package modelo.mundo;

public final class RegistroCombate {
    private final int ronda;
    private final String atacante;
    private final String objetivo;
    private final int dano;

    private final static int MINIMO_RONDAS = 1;
    private final static int DANO_MINIMO = 0;

    public RegistroCombate(int ronda, String atacante, String objetivo, int dano) {
        if (ronda < MINIMO_RONDAS)
            throw new IllegalArgumentException("La ronda debe ser mayor o igual a 1");
        if (atacante == null || atacante.isBlank())
            throw new IllegalArgumentException("El atacante es obligatorio");
        if (objetivo == null || objetivo.isBlank())
            throw new IllegalArgumentException("El objetivo es obligatorio");
        if (dano < DANO_MINIMO)
            throw new IllegalArgumentException("El daño no puede ser negativo");

        this.ronda = ronda;
        this.atacante = atacante;
        this.objetivo = objetivo;
        this.dano = dano;
    }

    public int getRonda() {
        return ronda;
    }

    public String getAtacante() {
        return atacante;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public int getDano() {
        return dano;
    }

    @Override
    public String toString() {
        return "Ronda " + ronda + ": " + atacante + " atacó a " + objetivo
                + " causando " + dano + " de daño";
    }
}