public class diretorHandler extends absHandler {
    @Override
    public void handleRequest(double valor) {
        if (valor > 5000) {
            System.out.println("Compra autorizada pelo diretor");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(valor);
        }
    }
}
