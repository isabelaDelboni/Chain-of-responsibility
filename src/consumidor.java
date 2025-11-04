public class consumidor {
    public static void main(String[] args) {

        absHandler comprador = new compradorHandler();
        absHandler gerente = new gerenteHandler();
        absHandler diretor = new diretorHandler();

        comprador.setNextHandle(gerente);
        gerente.setNextHandle(diretor);

        comprador.handleRequest(500);

        cadeiaFacade sistema = new cadeiaFacade();

        System.out.println("=== Teste da Cadeia Encapsulada ===");
        sistema.processarPedido(500);  
        sistema.processarPedido(3000);  
        sistema.processarPedido(10000); 
    }
}
