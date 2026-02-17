package juego;

import java.io.*;

public class GestorPersistencia {
	
	private String fichero = "partida_guardada.dat";
	
	public void guardarPartida(DatosPartida datos) {
        try {

            FileOutputStream fileOut = new FileOutputStream(fichero);
            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);

            objectOut.writeObject(datos);

            objectOut.close();
            System.out.println("Partida guardada correctamente en " + fichero);
            
        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
            e.printStackTrace();
        }
    }
	
	public DatosPartida cargarPartida() {
        try {
            File archivo = new File(fichero);
            if (!archivo.exists()) {
                return null;
            }

            FileInputStream fileIn = new FileInputStream(fichero);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);
            
            DatosPartida datos = (DatosPartida) objectIn.readObject();
            
            objectIn.close();
            return datos;

        } catch (Exception e) {
            System.out.println("❌ Error al cargar: " + e.getMessage());
            return null;
        }
    }
}
