public class Album implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private String artista;
    private String genero;
    private ArrayList<Cancion> canciones;
    
    public Album(String nombre, String artista, String genero) {
        this.nombre = nombre;
        this.artista = artista;
        this.genero = genero;
        this.canciones = new ArrayList<>();
    }
    
    // Getters y setters básicos
    public String getNombre() { return nombre; }
    public String getArtista() { return artista; }
    public String getGenero() { return genero; }
    public ArrayList<Cancion> getCanciones() { return canciones; }
    
    // Métodos adicionales
    public void addCancion(Cancion cancion) {
        canciones.add(cancion);
    }
    
    public void removeCancion(String nombre) {
        canciones.removeIf(c -> c.getNombre().equals(nombre));
    }
    
    public int getDuracionTotal() {
        return canciones.stream()
                       .mapToInt(Cancion::getDuracion)
                       .sum();
    }
    
    @Override
    public String toString() {
        return String.format("Álbum: %s - %s (%s) - %d canciones", 
            nombre, artista, genero, canciones.size());
    }
}