package clinica.excecao;

// usada para qualquer erro de regra ou de validação
public class AgendamentoException extends RuntimeException {
    public AgendamentoException(String mensagem) {
        super(mensagem);
    }
}
