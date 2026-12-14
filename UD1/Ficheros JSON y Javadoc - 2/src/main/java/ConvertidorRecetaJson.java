import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class ConvertidorRecetaJson {
    public void guardarRecetaEnJson(Receta receta, File jsonFile) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(receta);
            System.out.println("Objeto Receta guardado con éxito en el archivo JSON.");
        } catch (IOException e) {
            System.err.println("Error al escribir el archivo JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public Receta leerRecetaDesdeJson(File jsonFile) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Receta receta = mapper.readValue(jsonFile, Receta.class);
            System.out.println("Objeto Receta leído con éxito en el archivo JSON.");
            return receta;
        } catch (IOException e) {
            System.err.println("Error al leer la receta desde JSON: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
