import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import java.io.File;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import java.io.File;

public class Main {
    public static void main(String[] args) throws JAXBException {
        try {
            File archivoXml = new File("src/main/java/libreria.xml");

            if (!archivoXml.exists()) {
                System.err.println("Error: No se encuentra el archivo en la ruta 'src/libreria.xml'");
                return;
            }
            JAXBContext context = JAXBContext.newInstance(Libreria.class);

            Unmarshaller unmarshaller = context.createUnmarshaller();

            Libreria libreria = (Libreria) unmarshaller.unmarshal(archivoXml);

            System.out.println("LIBROS RECUPERADOS CON JAXB");
            for (Libro libro : libreria.getLibros()) {
                System.out.println("LIBRO " + libro.getCodigo());
                System.out.println("\tTítulo: " + libro.getTitulo());
                System.out.println("\tAutor: " + libro.getAutor());
                System.out.println("\tPrecio: " + libro.getPrecio() + "€");
                System.out.println("\tCantidad: " + libro.getCantidad());
                System.out.println("---------------------------------");
            }

        } catch (JAXBException e) {
            System.err.println("Error durante el proceso de Unmarshalling con JAXB.");
            e.printStackTrace();
        }
    }
}
