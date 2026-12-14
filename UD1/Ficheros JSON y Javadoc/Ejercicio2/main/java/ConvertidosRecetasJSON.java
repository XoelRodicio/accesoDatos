import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.io.File;
import java.io.IOException;

public class ConvertidosXML {

    Libreria libreria = new Libreria("Juan", 30);
    ObjectMapper mapper = new ObjectMapper();
    String json = mapper.writeValueAsString(libreria);
    System.out.println(json);

    }

