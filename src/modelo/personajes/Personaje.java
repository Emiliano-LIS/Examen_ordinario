package modelo.personajes;

public abstract class Personaje {
    private String nombre;
    private int vidaActual;
    private int vidaMaxima;
    protected int nivel;

    protected static final int VIDA_MINIMA = 0;
    protected static final int VIDA_POR_DEFECTO = 100;
    protected static final int NIVEL_POR_DEFECTO = 1;
    protected static final int NIVEL_MINIMO = 1;
    protected static final int DANO_MINIMO = 0;

    public Personaje(String nombre){
        this(nombre, VIDA_POR_DEFECTO, NIVEL_POR_DEFECTO);
    }
    public Personaje(String nombre, int vidaMaxima, int nivel){
        setNombre(nombre);
        setVidaMaxima(vidaMaxima);
        setNivel(nivel);
        setVidaActual(vidaMaxima);
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio o nulo");
        }
        this.nombre = nombre;
    }

    public void setNivel(int nivel) {
        if(nivel < NIVEL_MINIMO){
            throw new IllegalArgumentException("El nivel no puede ser inferior a " + NIVEL_MINIMO);
        }
    }

    public void setVidaMaxima(int vidaMaxima){
        if(vidaMaxima <= VIDA_MINIMA){
            throw new IllegalArgumentException("La vida maxima tiene que ser mayor a " + VIDA_MINIMA);
        } else {
            this.vidaMaxima = vidaMaxima;
        }
    }

    public void setVidaActual(int vidaActual){
        if(vidaActual < VIDA_MINIMA) {
            throw new IllegalArgumentException("La vida actual no puede ser menor a " + VIDA_MINIMA);
        } else if (vidaActual > vidaMaxima){
            throw new IllegalArgumentException("La vida actual no puede ser mayor a la vida maxima");
        } else {
            this.vidaActual = vidaActual;
        }
    }

    public void recibirDano(int dano){
        if(dano < DANO_MINIMO){
            throw new IllegalArgumentException("El daño tiene que ser mayor a " + DANO_MINIMO);
        }

        System.out.println(dano);

        if(dano > vidaMaxima){
            this.vidaActual=VIDA_MINIMA;
        } else {
            this.vidaActual-=dano;
        }
    }

    public int getVidaActual(){
        return vidaActual;
    }

    public boolean estaVivo(){
        if (vidaActual==VIDA_MINIMA){
            return false;
        } else {
            return true;
        }
    }

    public abstract void atacar(Personaje personaje);
    public abstract int calcularAtaque();
    public abstract void eliminarPersonaje();
}
