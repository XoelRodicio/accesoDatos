import java.io.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

public class Main {
    public static void main(String[] args) {
        File fichero = new File("Ejercicio1/src/libreria.xml");
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(fichero);
            doc.getDocumentElement().normalize();

            NodeList libros = doc.getElementsByTagName("libro");

            for (int i = 0; i < libros.getLength(); i++) {
                Node nodo = libros.item(i);
                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element libroElement = (Element) nodo;
                    System.out.println("Libro Código: " + libroElement.getAttribute("codigo"));

                    NodeList hijos = libroElement.getChildNodes();
                    for (int j = 0; j < hijos.getLength(); j++) {
                        Node hijo = hijos.item(j);
                        if (hijo.getNodeType() == Node.ELEMENT_NODE) {
                            switchElement(hijo);
                        }
                    }
                    System.out.println("-------------------------------------");
                }
            }
        } catch (ParserConfigurationException ex) {
            System.err.println("Error al crear el parser");
        } catch (IOException e) {
            System.err.println("Error al parsear el fichero");
        } catch (SAXException e) {
            throw new RuntimeException(e);
        }
    }

    private static void switchElement(Node nodo) {
        Element elemento = (Element) nodo;
        switch (elemento.getNodeName()) {
            case "titulo":
                System.out.println("\tTítulo: " + elemento.getTextContent());
                break;
            case "autor":
                System.out.println("\tAutor: " + elemento.getTextContent());
                break;
            case "precio":
                System.out.println("\tPrecio: " + elemento.getTextContent() + "€");
                break;
            case "cantidad":
                System.out.println("\tStock: " + elemento.getTextContent() + " unidades");
                break;
        }
    }
}
