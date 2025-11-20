public class Cliente {
    private String nombre;
    private String tipoCliente;
    private String contacto;

    public Cliente(String nombre, String tipoCliente, String contacto) {
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
        this.contacto = contacto;
    }
    public String obtenerInfo() {
        return nombre + " (" + tipoCliente + ")";
    }
}