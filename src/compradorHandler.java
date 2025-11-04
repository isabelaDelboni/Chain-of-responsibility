public class compradorHandler extends absHandler {
    @Override
    public void handleRequest(double valor) {
        if (valor <= 1000) {
            System.out.println("Compra autorizada pelo comprador");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(valor);
        }
    }
}
