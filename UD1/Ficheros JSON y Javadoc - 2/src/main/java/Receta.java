import java.util.List;

public class Receta {
    private String nombre;
    private String tiempo;
    private List<String> ingredientes;
    
    public Receta() {
    }

    public Receta(String nombre, String tiempo, List<String> ingredientes) {
        this.nombre = nombre;
        this.tiempo = tiempo;
        this.ingredientes = ingredientes;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTiempo() {
        return tiempo;
    }

    public void setTiempo(String tiempo) {
        this.tiempo = tiempo;
    }

    public List<String> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<String> ingredientes) {
        this.ingredientes = ingredientes;
    }

    @Override
    public String toString() {
        return "Receta{" +
                "nombre='" + nombre + '\'' +
                ", tiempo='" + tiempo + '\'' +
                ", ingredientes=" + ingredientes +
                '}';
    }
}
