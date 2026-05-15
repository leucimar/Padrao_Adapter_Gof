package adapter.pagamento;

/**
 * CLIENT (Gerenciador de Pedidos)
 *
 * Representa o sistema cliente que depende exclusivamente da
 * abstração ProcessadorPagamento — jamais de implementações concretas.
 *
 * Demonstra o DIP em ação: a dependência é injetada via construtor
 * (Injeção de Dependência), tornando GerenciadorPedidos completamente
 * desacoplado da implementação concreta do gateway de pagamento.
 */
public class GerenciadorPedidos {

    /**
     * Dependência declarada sobre a abstração (interface),
     * nunca sobre a implementação concreta — DIP (Martin, 2003).
     */
    private final ProcessadorPagamento processador;

    public GerenciadorPedidos(ProcessadorPagamento processador) {
        this.processador = processador;
    }

    /**
     * Finaliza um pedido processando o pagamento.
     * Este método não sabe — nem precisa saber — qual gateway
     * concreto está sendo utilizado. Respeita o OCP: se o gateway
     * mudar, basta injetar outro Adapter; este método permanece intacto.
     *
     * @param valor  Valor do pedido.
     * @param moeda  Moeda do pagamento (código ISO 4217).
     */
    public void finalizarPedido(double valor, String moeda) {
        System.out.printf("%n=== Finalizando pedido: %.2f %s ===%n", valor, moeda);

        ResultadoPagamento resultado = processador.processar(valor, moeda);

        if (resultado.isSucesso()) {
            System.out.println("✓ Pedido confirmado! Transação: " + resultado.getTransacaoId());
        } else {
            System.out.println("✗ Falha no pedido: " + resultado.getMensagem());
        }
    }
}
