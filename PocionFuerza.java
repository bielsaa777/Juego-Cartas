package juego;

public class PocionFuerza extends Cartas {
	
	public PocionFuerza() {
        super("Poción de Fuerza", 1);
    }

    @Override
    public String getDescripcion() {
        return "💪 Buff: Ganas +2 de Fuerza permanente.";
    }
    
    public void jugar(Entidad usuario, Entidad objetivo) {
        System.out.println(usuario.getNombre() + " bebe una poción roja burbujeante.");
        usuario.ganarFuerza(2);
    }

}
