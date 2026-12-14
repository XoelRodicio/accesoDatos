import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();
            PizzaHandler handler = new PizzaHandler();
            saxParser.parse(new File("src/libreria.xml"), handler);

        } catch (Exception e) {
            System.err.println("Error al procesar el documento XML.");
        }
    }
}

class PizzaHandler extends DefaultHandler {
    private boolean esTitulo = false;
    private boolean esAutor = false;
    private boolean esPrecio = false;
    private boolean esCantidad = false;

    @Override
    public void startDocument() {
        System.out.println("Inicio del documento");
    }
    @Override
    public void endDocument() {
        System.out.println("Fin del documento");
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        if (qName.equalsIgnoreCase("libro")) {
            String codigo = attributes.getValue("codigo");
            System.out.println("LIBRO " + codigo);
        } else if (qName.equalsIgnoreCase("titulo")) {
            esTitulo = true;
        } else if (qName.equalsIgnoreCase("autor")) {
            esAutor = true;
        } else if (qName.equalsIgnoreCase("precio")) {
            esPrecio = true;
        } else if (qName.equalsIgnoreCase("cantidad")) {
            esCantidad = true;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        String texto = new String(ch, start, length).trim();
        if (!texto.isEmpty()) {
            if (esTitulo) {
                System.out.println("\tTítulo: " + texto);
            } else if (esAutor) {
                System.out.println("\tAutor: " + texto);
            } else if (esPrecio) {
                System.out.println("\tPrecio: " + texto);
            } else if (esCantidad) {
                System.out.println("\tCantidad: " + texto);
            }
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        if (qName.equalsIgnoreCase("titulo")) {
            esTitulo = false;
        } else if (qName.equalsIgnoreCase("autor")) {
            esAutor = false;
        } else if (qName.equalsIgnoreCase("precio")) {
            esPrecio = false;
        } else if (qName.equalsIgnoreCase("cantidad")) {
            esCantidad = false;
        }
    }
}
