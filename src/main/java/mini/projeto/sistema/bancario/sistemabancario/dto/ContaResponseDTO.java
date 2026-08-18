package mini.projeto.sistema.bancario.sistemabancario.dto;

import java.math.BigDecimal;

public class ContaResponseDTO {

    private Long idOrigem;
    private Long idDestino;
    private String mensagem;
    private BigDecimal valor;
    
    public ContaResponseDTO(Long idOrigem, Long idDestino, String mensagem, BigDecimal valor) {
        this.idOrigem = idOrigem;
        this.idDestino = idDestino;
        this.mensagem = mensagem;
        this.valor = valor;

         }

    public Long getIdOrigem() {
        return idOrigem;
    }

    public void setIdOrigem(Long idOrigem) {
        this.idOrigem = idOrigem;
    }

    public Long getIdDestino() {
        return idDestino;
    }

    public void setIdDestino(Long idDestino) {
        this.idDestino = idDestino;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }


    }
