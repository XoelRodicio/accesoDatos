import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

// Definimos el orden en el que se leerán/escribirán los elementos hijo (opcional)
@XmlType(propOrder = {"titulo", "autor", "precio", "cantidad"})
public class Libro {
    private String codigo;
    private String titulo;
    private String autor;
    private double precio;
    private int cantidad;

    // Constructor vacío obligatorio para JAXB
    public Libro() {}

    public Libro(String codigo, String titulo, String autor, double precio, int cantidad) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    @XmlAttribute(name = "codigo") // Mapea el atributo dentro de <libro codigo="...">
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    @XmlElement(name = "titulo")
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    @XmlElement(name = "autor")
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    @XmlElement(name = "precio")
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    @XmlElement(name = "cantidad")
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}

