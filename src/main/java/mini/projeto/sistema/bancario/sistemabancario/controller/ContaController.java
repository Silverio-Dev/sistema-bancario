package mini.projeto.sistema.bancario.sistemabancario.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import mini.projeto.sistema.bancario.sistemabancario.dto.ContaResponseDTO;
import mini.projeto.sistema.bancario.sistemabancario.dto.DepositoResponseDTO;
import mini.projeto.sistema.bancario.sistemabancario.dto.SaqueResponseDto;
import mini.projeto.sistema.bancario.sistemabancario.model.Conta;
import mini.projeto.sistema.bancario.sistemabancario.service.ContaService;

@RestController
@RequestMapping("/conta")
@RequiredArgsConstructor
public class ContaController {

    private final ContaService contaService;

    @GetMapping
    public List<Conta> buscartodas(){
        return contaService.buscarTodas();
    }

    @GetMapping("/{id}")
    public Conta buscarPorId(@PathVariable Long id) {
        return contaService.buscarPorId(id);
    }

    @PostMapping
    public Conta criarConta(@RequestBody Conta conta) {
        return contaService.criarConta(conta);
    }

    @PostMapping("/{id}/deposito")
    public DepositoResponseDTO deposito(@PathVariable Long id, @RequestBody BigDecimal dinheiro) {
        Conta conta = contaService.buscarPorId(id);
        contaService.depositar(conta, dinheiro);
        return new DepositoResponseDTO(id, dinheiro, "O Deposito foi realizado!");
    }
    
    @PostMapping("/sacar/{id}")
    public SaqueResponseDto sacar(@PathVariable Long id, @RequestParam BigDecimal valor) {
        contaService.sacar(id, valor);
        return new SaqueResponseDto(id, valor, "Saque feito com sucesso!");
    }

    @PostMapping("/{idOrigem}/{idDestino}/{valor}")
    public ContaResponseDTO pix(@PathVariable Long idOrigem, @PathVariable Long idDestino, @PathVariable BigDecimal valor) {
        contaService.pix(idOrigem, idDestino, valor);
            return new ContaResponseDTO(idOrigem, idDestino, "Pix enviado com sucesso!!", valor);
    }

    @DeleteMapping("/{id}")
    public String deletarConta(@PathVariable Long id) {
        contaService.deletarConta(id);
        return "Conta Excluida com sucesso!!";
    }
    
}
