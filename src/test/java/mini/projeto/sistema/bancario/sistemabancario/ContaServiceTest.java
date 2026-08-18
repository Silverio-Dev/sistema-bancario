package mini.projeto.sistema.bancario.sistemabancario;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import mini.projeto.sistema.bancario.sistemabancario.exception.RecursoNaoEncontradoException;
import mini.projeto.sistema.bancario.sistemabancario.model.Cliente;
import mini.projeto.sistema.bancario.sistemabancario.model.Conta;
import mini.projeto.sistema.bancario.sistemabancario.repository.ClienteRepository;
import mini.projeto.sistema.bancario.sistemabancario.repository.ContaRepository;
import mini.projeto.sistema.bancario.sistemabancario.service.ContaService;

@ExtendWith(MockitoExtension.class)
public class ContaServiceTest {
    @Mock
    ContaRepository contaRepository;
    @Mock
    ClienteRepository clienteRepository;

    @InjectMocks
    ContaService contaService;



    @Test
    public void deveBuscarUmaContaPeloId() {
        Conta conta = new Conta();
        Long id = 1L;
        conta.setId(1L);
        when(contaRepository.findById(id)).thenReturn(Optional.of(conta));
        contaService.buscarPorId(id);
        assertEquals(conta, contaService.buscarPorId(id));
    }


    @Test
    @DisplayName("Id nao foi encontrado!!")
    public void develancarUmaExcecaoSeIdNaoExistir() {
        Long id = 33L;
        when(contaRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class, () -> contaService.buscarPorId(id));
    }

    @Test
    public void develancarExcecaoQuandoContaNaoExistir(){
        when(contaRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class,() -> {
        contaService.buscarPorId(999L);
        });
    }

    @Test
    public void deveDepositar(){
        Conta conta = new Conta();
        conta.setSaldo(new BigDecimal("200.00"));
        contaService.depositar(conta, new java.math.BigDecimal("500.00"));
        assertEquals(new BigDecimal("700.00"), conta.getSaldo(), "Deposito realizado com sucesso!");
    }

    @Test
    public void sacarDinheiroDesejado(){
        Conta conta = new Conta();
        conta.setSaldo(new BigDecimal("1000.00"));
        when(contaRepository.findById(5L)).thenReturn(Optional.of(conta));
        contaService.sacar(5L, new BigDecimal("600.00"));
        assertEquals(new BigDecimal("400.00"), conta.getSaldo());
    }

    @Test
    public void devecriarConta(){
        Conta conta = new Conta();
        conta.setNumeroDeConta("555693");
        conta.setSaldo(new BigDecimal("300.00"));
        conta.setTipo("Corrente");
        Cliente cliente = new Cliente();
        UUID id = UUID.randomUUID();
        cliente.setId(id);
        conta.setCliente(cliente);
        when(clienteRepository.findById(id)).thenReturn(Optional.of(cliente));
        when(contaRepository.save(conta)).thenReturn(conta);
        contaService.criarConta(conta);
        verify(contaRepository).save(conta);
        assertEquals(cliente, conta.getCliente());
    }

    @Test
    public void develancarExcecaoQuandoClienteNaoExistir(){
        Conta conta = new Conta();
        Cliente cliente = new Cliente();
        UUID id = UUID.randomUUID();
        cliente.setId(id);
        conta.setCliente(cliente);

        when(clienteRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class, () -> {
            contaService.criarConta(conta);
        });
    }


}