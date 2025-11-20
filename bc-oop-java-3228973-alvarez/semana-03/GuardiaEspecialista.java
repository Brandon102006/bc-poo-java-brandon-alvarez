public class GuardiaEspecialista extends Guardia {
    private String especialidad;
    public GuardiaEspecialista(String nombre, int experiencia, boolean disponible, String especialidad) {
        super(nombre, experiencia, disponible);
        this.especialidad = especialidad;
    }
}