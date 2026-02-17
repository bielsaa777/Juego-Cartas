package juego;

import java.io.Serializable;

public abstract class Cartas implements Serializable {
    protected String nombre;
    protected int costeEnergia;

    public Cartas(String nombre, int costeEnergia) {
        this.nombre = nombre;
        this.costeEnergia = costeEnergia;
    }

    public abstract void jugar(Entidad usuario, Entidad objetivo);

    public abstract String getDescripcion();
    
    public String getNombre() {
        return nombre;
    }
    
    public int getCoste() {
    	return costeEnergia;
    }
}