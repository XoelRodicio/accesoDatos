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

            LibreriaHandler handler = new LibreriaHandler();
            saxParser.parse(new File("src/libreria.xml"), handler);

        } catch (Exception e) {
            System.err.println("Error al procesar el documento XML.");
        }
    }
}

class LibreriaHandler extends DefaultHandler {
    private boolean esTitulo = false;
    private boolean esAutor = false;
    private boolean esPrecio = false;
    private boolean esCantidad = false;

    private StringBuilder bufferTexto = new StringBuilder();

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

        bufferTexto.setLength(0);
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        if (esTitulo || esAutor || esPrecio || esCantidad) {
            bufferTexto.append(ch, start, length);
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        String texto = bufferTexto.toString().trim();

        if (qName.equalsIgnoreCase("titulo")) {
            if (!texto.isEmpty()) System.out.println("\tTítulo: " + texto);
            esTitulo = false;
        } else if (qName.equalsIgnoreCase("autor")) {
            if (!texto.isEmpty()) System.out.println("\tAutor: " + texto);
            esAutor = false;
        } else if (qName.equalsIgnoreCase("precio")) {
            if (!texto.isEmpty()) System.out.println("\tPrecio: " + texto);
            esPrecio = false;
        } else if (qName.equalsIgnoreCase("cantidad")) {
            if (!texto.isEmpty()) System.out.println("\tCantidad: " + texto);
            esCantidad = false;
        } else if (qName.equalsIgnoreCase("libro")) {
            System.out.println("---------------------------------");
        }
    }
}
