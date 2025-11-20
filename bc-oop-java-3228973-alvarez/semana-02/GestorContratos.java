import java.util.ArrayList;

public class GestorContratos {
    private ArrayList<ContratoSeguridad> contratos;
    public GestorContratos() { contratos = new ArrayList<>(); }
    public void agregarContrato(ContratoSeguridad c) { contratos.add(c); }
    public void mostrarContratos() {
        for (ContratoSeguridad c : contratos) {
            System.out.println(c.obtenerResumen());
        }
    }
    public int contarContratos() { return contratos.size(); }
}