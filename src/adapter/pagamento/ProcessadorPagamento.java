package adapter.pagamento;

/**
 * TARGET (Interface Alvo)
 *
 * Define o contrato esperado pelo sistema cliente moderno.
 * O cliente depende exclusivamente desta abstração, jamais
 * de implementações concretas — princípio DIP (Martin, 2003).
 *
 * SEM o padrão Adapter, o cliente seria forçado a depender
 * diretamente de PayPalLegadoService, violando:
 *   - DIP: dependência de concreção, não de abstração
 *   - OCP: qualquer troca de gateway exigiria modificar o cliente
 */
public interface ProcessadorPagamento {

    /**
     * Processa um pagamento no domínio moderno.
     *
     * @param valor  Valor monetário em reais (BRL), com precisão decimal.
     * @param moeda  Código ISO 4217 da moeda (ex: "BRL", "USD").
     * @return       ResultadoPagamento contendo status e identificador da transação.
     */
    ResultadoPagamento processar(double valor, String moeda);
}
