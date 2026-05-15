package adapter.pagamento;

import java.util.Map;

/**
 * ADAPTER (por Objeto — Composição)
 *
 * Converte a interface de PayPalLegadoService para a interface
 * ProcessadorPagamento esperada pelo sistema cliente.
 *
 * Responsabilidades deste Adapter:
 *   1. CONVERSÃO DE TIPO (double → long): transforma reais decimais
 *      em centavos inteiros exigidos pela API legada, usando
 *      Math.round() para evitar erros de ponto flutuante.
 *   2. CONVERSÃO DE RESULTADO (Map → ResultadoPagamento): desempacota
 *      o mapa heterogêneo e constrói um objeto tipado do domínio moderno.
 *   3. VALIDAÇÃO DE MOEDA: a API legada não suporta multi-moeda;
 *      o Adapter intercepta currencies inválidas antes de repassar.
 *
 * Por que COMPOSIÇÃO e não herança?
 *   - Composição respeita o encapsulamento: o Adapter não acessa
 *     internals do Adaptee via herança protegida.
 *   - Permite adaptar interfaces (não só classes), e uma classe pode
 *     implementar múltiplas interfaces Target.
 *   - Java não suporta herança múltipla de classes; herança limitaria
 *     a hierarquia de ProcessadorPagamento.
 *
 * Princípios SOLID atendidos:
 *   OCP: novas implementações de ProcessadorPagamento podem ser
 *        adicionadas sem modificar o cliente (GerenciadorPedidos).
 *   DIP: GerenciadorPedidos depende da abstração ProcessadorPagamento,
 *        não da concreção PayPalLegadoService (Martin, 2003).
 */
public class PayPalAdapter implements ProcessadorPagamento {

    /**
     * Instância do serviço legado mantida por COMPOSIÇÃO.
     * O Adapter "possui" um Adaptee, não "é" um Adaptee.
     */
    private final PayPalLegadoService payPalLegado;

    /**
     * Taxa de câmbio aplicada quando a moeda da requisição é USD.
     * Em produção, este valor viria de um serviço externo de cotação.
     */
    private static final double TAXA_BRL_PARA_USD = 5.05;

    /**
     * Moeda nativa suportada pelo serviço legado.
     */
    private static final String MOEDA_SUPORTADA_LEGADO = "BRL";

    public PayPalAdapter(PayPalLegadoService payPalLegado) {
        if (payPalLegado == null) {
            throw new IllegalArgumentException("PayPalLegadoService não pode ser nulo.");
        }
        this.payPalLegado = payPalLegado;
    }

    /**
     * {@inheritDoc}
     *
     * Implementa a lógica de adaptação em três etapas:
     *   (1) Validação e normalização da moeda de entrada.
     *   (2) Conversão do tipo monetário (double BRL → long centavos).
     *   (3) Delegação ao Adaptee e mapeamento da resposta.
     */
    @Override
    public ResultadoPagamento processar(double valor, String moeda) {

        // -----------------------------------------------------------------
        // ETAPA 1: Validação de entrada e normalização de moeda
        // -----------------------------------------------------------------
        if (valor <= 0) {
            return new ResultadoPagamento(false, null, "Valor de pagamento inválido: " + valor);
        }

        double valorEmBRL = normalizarParaBRL(valor, moeda);
        if (valorEmBRL < 0) {
            return new ResultadoPagamento(false, null,
                    "Moeda não suportada pelo gateway legado: " + moeda);
        }

        // -----------------------------------------------------------------
        // ETAPA 2: CONVERSÃO DE TIPO — Ponto central do Adapter
        //   double (reais) → long (centavos)
        //   Math.round() evita imprecisão de ponto flutuante.
        //   Ex: 100.99 BRL → 10099 centavos (não 10098 por erro de arredondamento)
        // -----------------------------------------------------------------
        long centavos = Math.round(valorEmBRL * 100);

        System.out.printf("[PayPalAdapter] Convertendo %.2f %s → %d centavos BRL%n",
                valor, moeda, centavos);

        // -----------------------------------------------------------------
        // ETAPA 3: Delegação ao Adaptee e mapeamento de resultado
        //   Map<String,Object> → ResultadoPagamento (tipado e seguro)
        // -----------------------------------------------------------------
        Map<String, Object> respostaLegada = payPalLegado.cobrar(centavos);

        return mapearResposta(respostaLegada);
    }

    /**
     * Converte o valor para BRL conforme a moeda informada.
     *
     * @return valor em BRL, ou -1.0 se a moeda for desconhecida.
     */
    private double normalizarParaBRL(double valor, String moeda) {
        if (moeda == null) return -1.0;
        switch (moeda.toUpperCase()) {
            case "BRL": return valor;
            case "USD": return valor * TAXA_BRL_PARA_USD;
            default:    return -1.0;
        }
    }

    /**
     * Converte o Map heterogêneo retornado pelo Adaptee em um
     * objeto de domínio fortemente tipado (ResultadoPagamento).
     */
    private ResultadoPagamento mapearResposta(Map<String, Object> respostaLegada) {
        Boolean ok       = (Boolean) respostaLegada.get("ok");
        String  idTrans  = (String)  respostaLegada.get("id");
        String  erro     = (String)  respostaLegada.get("erro");

        if (Boolean.TRUE.equals(ok)) {
            return new ResultadoPagamento(true, idTrans, "Pagamento processado com sucesso.");
        } else {
            return new ResultadoPagamento(false, null,
                    erro != null ? erro : "Falha desconhecida no gateway legado.");
        }
    }
}
