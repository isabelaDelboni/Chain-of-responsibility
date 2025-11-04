public class cadeiaFacade {
    private absHandler cadeia;

    public cadeiaFacade() {
        absHandler comprador = new compradorHandler();
        absHandler gerente = new gerenteHandler();
        absHandler diretor = new diretorHandler();

        comprador.setNextHandle(gerente);
        gerente.setNextHandle(diretor);

        this.cadeia = comprador;
    }

    public void processarPedido(double valor) {
        cadeia.handleRequest(valor);
    }
}
