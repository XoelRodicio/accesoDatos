import java.io.File;

public class Main {
    public static void main(String[] args) {
        File jsonFile = new File("Ejercicio2/main/java/recetas.json");
        File xmlFile = new File("Ejercicio2/main/java/recetas.xml");

        ConvertidosXML convertidor = new ConvertidosXML();

        convertidor.xmlAjson(xmlFile, jsonFile);
        convertidor.jsonAxml(jsonFile, xmlFile);
    }
}
