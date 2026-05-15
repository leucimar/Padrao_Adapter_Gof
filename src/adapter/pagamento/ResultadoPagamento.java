package adapter.pagamento;

/**
 * Objeto de valor (Value Object) que encapsula o resultado
 * de uma operação de pagamento no domínio do sistema moderno.
 */
public class ResultadoPagamento {

    private final boolean sucesso;
    private final String transacaoId;
    private final String mensagem;

    public ResultadoPagamento(boolean sucesso, String transacaoId, String mensagem) {
        this.sucesso    = sucesso;
        this.transacaoId = transacaoId;
        this.mensagem   = mensagem;
    }

    public boolean isSucesso()       { return sucesso; }
    public String getTransacaoId()   { return transacaoId; }
    public String getMensagem()      { return mensagem; }

    @Override
    public String toString() {
        return String.format("ResultadoPagamento{sucesso=%b, transacaoId='%s', mensagem='%s'}",
                sucesso, transacaoId, mensagem);
    }
}
