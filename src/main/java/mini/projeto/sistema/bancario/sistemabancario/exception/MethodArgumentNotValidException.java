package mini.projeto.sistema.bancario.sistemabancario.exception;

public class MethodArgumentNotValidException extends RuntimeException {

    public MethodArgumentNotValidException(String mensagem) {
        super(mensagem);
    }
    
}
