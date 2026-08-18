package mini.projeto.sistema.bancario.sistemabancario.dto;

import jakarta.validation.constraints.NotBlank;

public class ClienteRequestDTO {
    
    @NotBlank(message = "Nome é obrigatorio!")
    private String nome;
    @NotBlank(message = "cpf é obrigatorio!")
    private String cpf;
    @NotBlank(message = "Telefone é obrigatorio!")
    private String telefone;


    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    
    
    
    
    

}
