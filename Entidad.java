package juego;

import java.io.Serializable;

public class Entidad implements Serializable {

	protected String nombre;
    protected int vida;
    protected int vidaMaxima;
    protected int bloqueo;
    protected int fuerza;

    public Entidad(String nombre, int vidaMaxima) {
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vida = vidaMaxima;
        this.bloqueo = 0;
        this.fuerza = 0;
    }
    
    public void ganarFuerza(int cantidad) {
        this.fuerza += cantidad;
        System.out.println("💪 " + this.nombre + " gana " + cantidad + " de FUERZA.");
    }
    
    public void curar(int cantidad) {
    	this.vida += cantidad;
    	if (this.vida > this.vidaMaxima) {
    		this.vida = this.vidaMaxima;
    	}
    	System.out.println(this.nombre + " se cura " + cantidad + " puntos de vida.");
    }
    
    public void ganarBloqueo(int cantidad) {
        this.bloqueo += cantidad;
        System.out.println(this.nombre + " gana " + cantidad + " de bloqueo.");
    }
    
    public void recibirDamage(int cantidad) {
        int damageRestante = cantidad;

        if (this.bloqueo > 0) {
            if (damageRestante >= this.bloqueo) {
                damageRestante -= this.bloqueo;
                this.bloqueo = 0;
                System.out.println("¡" + this.nombre + " pierde todo su bloqueo!");
            } else {
                this.bloqueo -= damageRestante;
                damageRestante = 0;
                System.out.println("El bloqueo absorbe el daño.");
            }
        }

        if (damageRestante > 0) {
            this.vida -= damageRestante;
            if (this.vida < 0) this.vida = 0;
            System.out.println(this.nombre + " recibe " + damageRestante + " de daño directo.");
        }
    }
      
    public String getEstado() {
    	StringBuilder sb = new StringBuilder();

        sb.append(this.nombre + " ");

        sb.append(Colores.ROJO + "[HP: " + vida + "/" + vidaMaxima + "]" + Colores.RESET);

        if (this.bloqueo > 0) {
            sb.append(" " + Colores.AZUL + "[🛡️ " + bloqueo + "]" + Colores.RESET);
        }

        if (this.fuerza > 0) {
            sb.append(" " + Colores.PURPURA + "[💪 " + fuerza + "]" + Colores.RESET);
        }
        
        return sb.toString();
    }
    
    public boolean estaVivo() {
        return vida > 0;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getFuerza() {
    	return this.fuerza;
    }
    
}
