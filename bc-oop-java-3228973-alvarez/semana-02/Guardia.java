public class Guardia {
    private String nombre;
    private int experiencia;
    private boolean disponible;

    public Guardia(String nombre, int experiencia, boolean disponible) {
        this.nombre = nombre;
        this.experiencia = experiencia;
        this.disponible = disponible;
    }
    public String mostrarPerfil() {
        return nombre + " - Experiencia: " + experiencia + " años";
    }
}