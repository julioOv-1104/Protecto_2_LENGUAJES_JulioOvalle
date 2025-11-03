
package paquete.proyecto_2_lenguajes;

import InterfazGrafica.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CargarArchivoEntrada implements Runnable {
 
    private String ruta;
    private Analizador espacio;

    public CargarArchivoEntrada(String ruta, Analizador espacio) {
        this.ruta = ruta;
        this.espacio = espacio;
    }

    @Override
    public void run() {
        
        Path pathArchivo = Path.of(ruta);

        try {

            String archivoTexto = Files.readString(pathArchivo);


            try {
                espacio.getAreaTexto().setText(archivoTexto);

            } catch (Exception e) {
                System.out.println("ERROR DENTRO DEL RUN");
                e.printStackTrace();
            }

            System.out.println("\n");
            System.out.println("EL LARGO DEL ARCHIVO " + archivoTexto.length());
            System.out.println("---------------------------------LECTURA-------------------------------------");
            System.out.println("\n");

        } catch (IOException e) {
            System.out.println("ERROR AL LEER ARCHIVO DE ENTRADA: " + e.getMessage());
        }
        
    }
    
}
