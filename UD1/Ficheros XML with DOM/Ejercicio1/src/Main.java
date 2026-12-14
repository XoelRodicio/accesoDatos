import java.io.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;

public class Main {
    private static final int TITULO_LONG = 30;
    private static final int AUTOR_LONG = 50;
    private static final int REGISTRO_SIZE = 4 + (TITULO_LONG * 2) + (AUTOR_LONG * 2) + 8 + 4;

    public static void main(String[] args) {
        File ficheroAleatorio = new File("Ejercicio1/src/libreria.dat");
        File ficheroXMLDestino = new File("Ejercicio1/src/libreria.xml");

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            Element rootElement = doc.createElement("libreria");
            doc.appendChild(rootElement);

            try (RandomAccessFile raf = new RandomAccessFile(ficheroAleatorio, "r")) {
                while (raf.getFilePointer() < raf.length()) {
                    int id = raf.readInt();

                    char[] tituloChars = new char[TITULO_LONG];
                    for (int i = 0; i < TITULO_LONG; i++) {
                        tituloChars[i] = raf.readChar();
                    }
                    String titulo = new String(tituloChars).trim();

                    char[] autorChars = new char[AUTOR_LONG];
                    for (int i = 0; i < AUTOR_LONG; i++) {
                        autorChars[i] = raf.readChar();
                    }
                    String autor = new String(autorChars).trim();

                    double precio = raf.readDouble();
                    int cantidad = raf.readInt();

                    Element libro = doc.createElement("libro");
                    libro.setAttribute("codigo", String.valueOf(id));

                    Element elTitulo = doc.createElement("titulo");
                    elTitulo.setTextContent(titulo);
                    libro.appendChild(elTitulo);

                    Element elAutor = doc.createElement("autor");
                    elAutor.setTextContent(autor);
                    libro.appendChild(elAutor);

                    Element elPrecio = doc.createElement("precio");
                    elPrecio.setTextContent(String.valueOf(precio));
                    libro.appendChild(elPrecio);

                    Element elCantidad = doc.createElement("cantidad");
                    elCantidad.setTextContent(String.valueOf(cantidad));
                    libro.appendChild(elCantidad);
                    rootElement.appendChild(libro);
                }
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();

            transformer.setOutputProperty(OutputKeys.INDENT, "yes");

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(ficheroXMLDestino);
            transformer.transform(source, result);

            System.out.println("XML creado correctamente");

        } catch (ParserConfigurationException | TransformerException e) {
            System.err.println("Error al crear el parser: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error crear el archivo: " + e.getMessage());
        }
    }
}
