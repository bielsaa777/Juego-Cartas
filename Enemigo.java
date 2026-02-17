package juego;

public class Enemigo extends Entidad {
	
	private int proximoAtaque;
	
    public Enemigo(String nombre, int vidaMaxima) {
        super(nombre, vidaMaxima);
        this.proximoAtaque = 0;
    }
    
    public void intencion() {

        int num = (int) (Math.random() * 10) + 1;

        if (num <= 5) {
            this.proximoAtaque = 5;
            System.out.println("El " + this.nombre + " prepara un ataque normal.");
        } else if (num <= 8) {
            this.proximoAtaque = 10;
            System.out.println("El " + this.nombre + " está cargando un golpe fuerte.");
        } else {
            this.proximoAtaque = 0;
            System.out.println("El " + this.nombre + " descansa este turno.");
        }
    }
    
    public int accionEnemigo() {
        return this.proximoAtaque;
    }
    
    public void dibujar() {
        System.out.println(Colores.PURPURA);
        
        if (nombre.toLowerCase().contains("slime")) {
            System.out.println("      (   )   ");
            System.out.println("   (   o o   ) ");
            System.out.println("    (  ___  )  ");
            System.out.println("   ~~~~~~~~~~~ ");
        } else if (nombre.toLowerCase().contains("goblin")) {
            System.out.println("     <,.,>    ");
            System.out.println("     /( )\\    ");
            System.out.println("      / \\     ");
            System.out.println("     _\\ /_    ");
        } else if (nombre.toLowerCase().contains("dragon") || nombre.toLowerCase().contains("monstruo")) {
            System.out.println("    /\\_/\\    ");
            System.out.println("   ( o.o )   ");
            System.out.println("    > ^ <    ");
            System.out.println("   /  _  \\   ");
        } else {
            // Dibujo genérico
            System.out.println("     [ò_ó]     ");
            System.out.println("     /| |\\     ");
        }
        
        System.out.println(Colores.RESET);
    }

    public String getIntencion() {
        if (proximoAtaque > 0) {
            return "¡Va a atacar por " + proximoAtaque + " de daño!";
        } else {
            return "No va a atacar este turno.";
        }
    }
}