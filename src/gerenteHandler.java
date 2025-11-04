public class gerenteHandler extends absHandler {
    @Override
    public void handleRequest(double valor) {
        if (valor <= 5000) {
            System.out.println("Compra autorizada pelo gerente");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(valor);
        }
    }
}
