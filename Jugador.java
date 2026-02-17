package juego;

import java.util.ArrayList;
import java.util.Collections;

public class Jugador extends Entidad {
	
	private ArrayList<Cartas> mazo;
    private ArrayList<Cartas> mano;
    private ArrayList<Cartas> mazoDescarte;
    
    private int energiaActual;
    private int energiaMaxima;
	
    public Jugador(String nombre, int vidaMaxima) {
        super(nombre, vidaMaxima);
        this.mazo = new ArrayList<Cartas>();
        this.mano = new ArrayList<Cartas>();
        this.mazoDescarte = new ArrayList<Cartas>();
        this.energiaMaxima = 3;
        this.energiaActual = 3;
    }
    
    public void barajar() {
        Collections.shuffle(this.mazo);
    }
    
    public void rellenarEnergia() {
        this.energiaActual = this.energiaMaxima;
    }
    
    public void agregarCartaAlMazo(Cartas c) {
        mazo.add(c);
    }
    
    public void robar() {
        if (mazo.isEmpty()) {
            if (mazoDescarte.isEmpty()) {
                System.out.println("¡No quedan cartas ni en el mazo ni en el descarte!");
                return;
            } else {
                System.out.println("--- Barajando el descarte para crear un nuevo mazo ---");
                mazo.addAll(mazoDescarte);
                mazoDescarte.clear();
                Collections.shuffle(mazo);
            }
        }

        if (!mazo.isEmpty()) {
            Cartas c = mazo.get(0);
            mazo.remove(0);
            mano.add(c);
            System.out.println("Robas: " + c.getNombre());
        }
    }
    
    public boolean jugarCarta(int indice, Entidad objetivo) {
    	if (indice < 0 || indice >= getMano().size()) {
    		return false;
    	}

        Cartas c = getMano().get(indice);

        if (this.energiaActual >= c.getCoste()) {
        	
            this.energiaActual -= c.getCoste();

            c.jugar(this, objetivo);

            getMano().remove(indice);
            getMazoDescarte().add(c);
            
            return true;
        } else {       	
        	System.out.println("No tienes suficiente energía (Coste: " + c.getCoste() + ", Tienes: " + this.energiaActual + ")");
            return false;      	
        }
    }

	public void mostrarMano() {
        System.out.println("\n--- TU MANO ---");
        for (int i = 0; i < mano.size(); i++) {
            System.out.println("[" + i + "] " + mano.get(i).getNombre());
        }
    }
    
    public ArrayList<Cartas> getMano() {
        return mano;
    }
    
    public int getEnergiaActual() {
        return this.energiaActual;
    }

    public int getEnergiaMaxima() {
        return this.energiaMaxima;
    }
    
    public String getInfoEnergia() {
        return Colores.AMARILLO + "[⚡ Energía: " + getEnergiaActual() + "/" + getEnergiaMaxima() + "]" + Colores.RESET;
    }
    
    private ArrayList<Cartas> getMazoDescarte() {
		return this.mazoDescarte;
	}
    
    public void descartarMano() {
        if (!mano.isEmpty()) {
            System.out.println("Descartando mano restante...");
            mazoDescarte.addAll(mano);
            mano.clear();
        }
    }
}