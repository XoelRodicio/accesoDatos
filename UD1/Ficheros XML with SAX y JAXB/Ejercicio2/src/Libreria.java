import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "libreria") // Corresponde al nodo raíz <libreria> del XML
public class Libreria {
    private List<Libro> libros = new ArrayList<>();

    // Constructor vacío obligatorio
    public Libreria() {}

    @XmlElement(name = "libro") // Cada elemento de la lista mapea una etiqueta <libro>
    public List<Libro> getLibros() { return libros; }
    public void setLibros(List<Libro> libros) { this.libros = libros; }
}
