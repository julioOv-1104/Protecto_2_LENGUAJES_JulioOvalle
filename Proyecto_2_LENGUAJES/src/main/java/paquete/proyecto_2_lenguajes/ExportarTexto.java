
package paquete.proyecto_2_lenguajes;

import java.io.*;

public class ExportarTexto {
    
    public void guardarTextoEnArchivo(String texto){
    File archivo = new File("textoExportado.txt");
    
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))){
            bw.write(texto);//guarda el texto de entrada como texto plano en un archivo txt
            
        } catch (Exception e) {
            System.out.println("ERROR AL EXPORTAR EL TEXTO");
            e.printStackTrace();
        }
        
    }
    
}
