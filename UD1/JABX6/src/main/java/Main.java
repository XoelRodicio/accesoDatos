import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import java.io.File;

public class Main {
    public static void main(String[] args) throws JAXBException {
        try {
            Libro libro = new Libro(3, "El patito feo", "Hans Topo", 19.45, 6);
            Libro libro2 = new Libro(4, "Los tres cerditos", "Hans Mole", 19.45, 6);
            Libreria libreria = new Libreria();
            libreria.anhadirLibro(libro);
            libreria.anhadirLibro(libro2);
            JAXBContext context = JAXBContext.newInstance(Libreria.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            marshaller.marshal(libreria, System.out);
            marshaller.marshal(libreria, new File("src/main/java/libreria.xml"));

        } catch (JAXBException e) {
            System.err.println("Error durante el proceso de Unmarshalling con JAXB.");
            e.printStackTrace();
        }
    }
}
