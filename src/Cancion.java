public class Cancion implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private int duracion; // en segundos
    
    public Cancion(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }
    
    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }
    
    @Override
    public String toString() {
        return String.format("%s (%d:%02d)", 
            nombre, duracion/60, duracion%60);
    }
}