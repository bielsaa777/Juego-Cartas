package juego;

import java.io.Serializable;

public class DatosPartida implements Serializable {
	
	public Jugador jugador;
    public Enemigo enemigo;
    public int nivel;

    public DatosPartida(Jugador j, Enemigo e, int n) {
        this.jugador = j;
        this.enemigo = e;
        this.nivel = n;       
    }
}
