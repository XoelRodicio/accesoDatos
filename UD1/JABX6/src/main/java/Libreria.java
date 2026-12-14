
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "libreria")
public class Libreria {

    private List<Libro> libros = new ArrayList<>();

    public Libreria() {}

    public void anhadirLibro(Libro libro) {
        libros.add(libro);
    }
    @XmlElement(name = "libro")
    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros != null ? libros : new ArrayList<>();
    }
}

