package mini.projeto.sistema.bancario.sistemabancario.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class) 
        public ResponseEntity<String> naoencontrado(RecursoNaoEncontradoException ext) {
            return ResponseEntity.status(404)
            .body(ext.getMessage());
            
        }

    @ExceptionHandler(SaldoInsuficenteException.class)
        public ResponseEntity<String> indisponivel(SaldoInsuficenteException sfe){
            return ResponseEntity.status(400)
            .body(sfe.getMessage());

        }
    @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<String> obrigatorio(MethodArgumentNotValidException mnve){
              String mensagens = "";
              for (FieldError erro: mnve.getBindingResult().getFieldErrors()) {
                mensagens += erro.getDefaultMessage() + "\n";
              }
            return ResponseEntity.status(400)
            .body(mensagens);
        }



    

}
