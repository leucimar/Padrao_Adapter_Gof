package adapter.pagamento;

/**
 * Classe de entrada — demonstra o uso do padrão Adapter.
 *
 * Observe que a composição dos objetos (wiring) ocorre aqui,
 * na camada mais externa da aplicação, simulando um container
 * de Injeção de Dependência (Spring, Guice, etc.).
 *
 * Instruções para execução no Eclipse IDE:
 *   1. Crie um novo Java Project: File → New → Java Project
 *      Nome sugerido: "adapter-padrao-gof"
 *   2. Crie o pacote: src → New → Package → "adapter.pagamento"
 *   3. Copie cada arquivo .java para o pacote criado.
 *   4. Clique com botão direito em Main.java → Run As → Java Application
 *   5. A saída será exibida no console (View → Console).
 *
 * Versão mínima do Java: 8+
 */
public class Main {

    public static void main(String[] args) {

        // ---------------------------------------------------------------
        // COMPOSIÇÃO: montagem das dependências (wiring)
        // O cliente (GerenciadorPedidos) não instancia suas dependências.
        // ---------------------------------------------------------------
        PayPalLegadoService servicoLegado = new PayPalLegadoService();
        ProcessadorPagamento adapter      = new PayPalAdapter(servicoLegado);
        GerenciadorPedidos   gerenciador  = new GerenciadorPedidos(adapter);

        // ---------------------------------------------------------------
        // CENÁRIO 1: Pagamento em BRL — conversão double → centavos
        // ---------------------------------------------------------------
        gerenciador.finalizarPedido(250.75, "BRL");

        // ---------------------------------------------------------------
        // CENÁRIO 2: Pagamento em USD — conversão de moeda + centavos
        // ---------------------------------------------------------------
        gerenciador.finalizarPedido(19.99, "USD");

        // ---------------------------------------------------------------
        // CENÁRIO 3: Moeda inválida — Adapter intercepta antes do Adaptee
        // ---------------------------------------------------------------
        gerenciador.finalizarPedido(100.00, "EUR");

        // ---------------------------------------------------------------
        // CENÁRIO 4: Valor inválido — validação no Adapter
        // ---------------------------------------------------------------
        gerenciador.finalizarPedido(-50.00, "BRL");
    }
}
