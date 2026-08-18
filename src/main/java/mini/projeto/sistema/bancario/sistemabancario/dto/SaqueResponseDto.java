package mini.projeto.sistema.bancario.sistemabancario.dto;

import java.math.BigDecimal;

public class SaqueResponseDto {
    
    private Long idConta;
    private BigDecimal valor;
    private String mensagem;
    
    public SaqueResponseDto(Long idConta, BigDecimal valor, String mensagem) {
        this.idConta = idConta;
        this.valor = valor;
        this.mensagem = mensagem;
    }

    public Long getIdConta() {
        return idConta;
    }


    public void setIdConta(Long idConta) {
        this.idConta = idConta;
    }


    public BigDecimal getValor() {
        return valor;
    }


    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }


    public String getMensagem() {
        return mensagem;
    }


    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

}
