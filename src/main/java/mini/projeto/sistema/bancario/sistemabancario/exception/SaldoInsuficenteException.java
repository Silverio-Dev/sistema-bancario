package mini.projeto.sistema.bancario.sistemabancario.exception;

public class SaldoInsuficenteException extends RuntimeException {

    public SaldoInsuficenteException(String mensagem){
        super(mensagem);
    }
}
