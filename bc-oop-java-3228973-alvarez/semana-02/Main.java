public class Main {
    public static void main(String[] args) {
        Cliente cli = new Cliente("Empresa XYZ", "Corporativo", "3001234567");
        Guardia gua = new Guardia("Pedro Gomez", 5, true);
        ContratoSeguridad cs = new ContratoSeguridad(cli, gua, "Vigilancia", 1200000);
        GestorContratos gestor = new GestorContratos();
        gestor.agregarContrato(cs);
        gestor.mostrarContratos();
        System.out.println("Total contratos: " + gestor.contarContratos());
    }
}