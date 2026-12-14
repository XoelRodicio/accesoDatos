import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.io.File;
import java.io.IOException;

public class ConvertidosXML {

    public void jsonAxml(File jsonFile, File xmlFile) {
        try {
            ObjectMapper jsonMapper = new ObjectMapper();
            JsonNode jsonNode = jsonMapper.readTree(jsonFile);

            XmlMapper xmlMapper = new XmlMapper();
            xmlMapper.writerWithDefaultPrettyPrinter().writeValue(xmlFile, jsonNode);

            System.out.println("Fichero JSON convertido a XML con éxito.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void xmlAjson(File xmlFile, File jsonFile) {
        try {
            XmlMapper xmlMapper = new XmlMapper();
            JsonNode jsonNode = xmlMapper.readTree(xmlFile);

            ObjectMapper jsonMapper = new ObjectMapper();
            jsonMapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, jsonNode);

            System.out.println("Fichero XML convertido a JSON con éxito.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

