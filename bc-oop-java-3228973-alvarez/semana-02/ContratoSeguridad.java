public class ContratoSeguridad {
    private Cliente cliente;
    private Guardia guardia;
    private String tipoServicio;
    private double valorMensual;

    public ContratoSeguridad(Cliente cliente, Guardia guardia, String tipoServicio, double valorMensual) {
        this.cliente = cliente;
        this.guardia = guardia;
        this.tipoServicio = tipoServicio;
        this.valorMensual = valorMensual;
    }
    public String obtenerResumen() {
        return cliente.obtenerInfo() + " | Servicio: " + tipoServicio + " | Guardia: " + guardia.mostrarPerfil();
    }
}