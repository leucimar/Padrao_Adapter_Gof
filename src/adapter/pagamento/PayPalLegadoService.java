package adapter.pagamento;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * ADAPTEE (Adaptado / Sistema Legado)
 *
 * Representa uma biblioteca ou serviço externo com interface
 * incompatível com a interface alvo (ProcessadorPagamento).
 *
 * As incompatibilidades são intencionais e demonstram o problema real:
 *   1. Tipo do valor: long (centavos inteiros) vs double (reais decimais)
 *   2. Ausência do parâmetro "moeda" — hardcoded para USD internamente
 *   3. Tipo de retorno: Map<String,Object> vs ResultadoPagamento
 *   4. Nome do método: "cobrar()" vs "processar()"
 *
 * Esta classe NÃO pode ser modificada (cenário de biblioteca de terceiro
 * ou sistema legado sem código-fonte sob controle da equipe).
 */
public class PayPalLegadoService {

    /**
     * Executa uma cobrança na API legada do PayPal.
     *
     * @param centavos  Valor em centavos inteiros (ex: 10099 = R$ 100,99).
     * @return          Mapa com chaves "ok" (Boolean), "id" (String) e "erro" (String).
     */
    public Map<String, Object> cobrar(long centavos) {
        Map<String, Object> resposta = new HashMap<>();

        if (centavos <= 0) {
            resposta.put("ok",   Boolean.FALSE);
            resposta.put("id",   null);
            resposta.put("erro", "Valor inválido para cobrança.");
            return resposta;
        }

        // Simula integração bem-sucedida com gateway legado
        String idTransacao = "PP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        resposta.put("ok",   Boolean.TRUE);
        resposta.put("id",   idTransacao);
        resposta.put("erro", null);

        System.out.printf("[PayPalLegadoService] Cobrança de %d centavos efetuada. ID: %s%n",
                centavos, idTransacao);

        return resposta;
    }
}
