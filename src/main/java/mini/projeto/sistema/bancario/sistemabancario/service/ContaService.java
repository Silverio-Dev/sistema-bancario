package mini.projeto.sistema.bancario.sistemabancario.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import mini.projeto.sistema.bancario.sistemabancario.exception.RecursoNaoEncontradoException;
import mini.projeto.sistema.bancario.sistemabancario.exception.SaldoInsuficenteException;
import mini.projeto.sistema.bancario.sistemabancario.model.Cliente;
import mini.projeto.sistema.bancario.sistemabancario.model.Conta;
import mini.projeto.sistema.bancario.sistemabancario.repository.ClienteRepository;
import mini.projeto.sistema.bancario.sistemabancario.repository.ContaRepository;

@Service
@RequiredArgsConstructor
public class ContaService {
    
    private final ContaRepository contaRepository;
    private final ClienteRepository clienteRepository;


    public List<Conta> buscarTodas() {
        return contaRepository.findAll();
    }

    public Conta criarConta(Conta conta) {
        Cliente cliente = clienteRepository.findById(conta.getCliente().getId())
        .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente nao encontrado."));
        conta.setCliente(cliente);
        return contaRepository.save(conta);
    }

    public void depositar(Conta conta, BigDecimal dinheiro){
        conta.setSaldo(conta.getSaldo().add(dinheiro));
    }

    public Conta buscarPorId(Long id) {
        return contaRepository.findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Conta não foi encontrado!"));
    }

    public Conta sacar(Long id, BigDecimal valor) {
        Conta conta = contaRepository.findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Conta nao encontrada."));
        if (conta.getSaldo().compareTo(valor) >= 0) {
            conta.setSaldo(conta.getSaldo().subtract(valor));
            contaRepository.save(conta);
            return conta;
        } else {
            throw new SaldoInsuficenteException("Saldo Insuficiente!");
        }
    }

    public void pix(Long idOrigem, Long idDestino, BigDecimal valor){
        Conta contaOrigem = contaRepository.findById(idOrigem)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Conta nao encontrada."));
        Conta contaDestino = contaRepository.findById(idDestino)
        .orElseThrow(()-> new RecursoNaoEncontradoException("Conta nao encontrada."));

        if (contaOrigem.getSaldo().compareTo(valor) >= 0) {
            contaOrigem.setSaldo(contaOrigem.getSaldo().subtract(valor));
            contaDestino.setSaldo(contaDestino.getSaldo().add(valor));
            contaRepository.save(contaOrigem);
            contaRepository.save(contaDestino);
        } else {
             throw new SaldoInsuficenteException("Saldo Insuficiente!");
        }
    }

    public void deletarConta(Long id ) {
        contaRepository.findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Conta nao encontrada."));
        contaRepository.deleteById(id);
        
    }
 }
