import java.io.File;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            File jsonFile = new File("src/main/java/recetas.json");

            ConvertidorRecetaJson convertidor = new ConvertidorRecetaJson();
            Receta receta = new Receta("Tortilla", "60", List.of("Patata", "Huevo", "Sal"));

            System.out.println("--- Guardando Receta ---");
            convertidor.guardarRecetaEnJson(receta, jsonFile);

            System.out.println("--- Leyendo Receta ---");
            Receta recetaLeer = convertidor.leerRecetaDesdeJson(jsonFile);

            System.out.println("--- Contenido Receta ---");
            System.out.println(recetaLeer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
