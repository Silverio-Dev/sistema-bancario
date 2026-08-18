package mini.projeto.sistema.bancario.sistemabancario;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import mini.projeto.sistema.bancario.sistemabancario.dto.ClienteRequestDTO;
import mini.projeto.sistema.bancario.sistemabancario.exception.RecursoNaoEncontradoException;
import mini.projeto.sistema.bancario.sistemabancario.model.Cliente;
import mini.projeto.sistema.bancario.sistemabancario.repository.ClienteRepository;
import mini.projeto.sistema.bancario.sistemabancario.service.ClienteService;


@ExtendWith(MockitoExtension.class)
public class ClienteServiceTest {

    @InjectMocks
    ClienteService clienteService;

    @Mock
    ClienteRepository clienteRepository;


    @Test
    @DisplayName("Cliente nao foi encontrado!!")
    public void deveLancarumaExcessaoQuandoClienteNaoForEncontrado(){
        UUID id = UUID.randomUUID();
        when(clienteRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class,
             () -> clienteService.buscarPorid(id));
    }
    
     @Test
    public void deveDeletarClienteComSucesso(){
        UUID id = UUID.randomUUID();
        when(clienteRepository.findById(id)).thenReturn(Optional.of(new Cliente()));
        clienteService.deletar(id);
        verify(clienteRepository).deleteById(id);
    }

    @Test
    public void deveCriarClientecomSucesso() {
        Cliente cliente = new Cliente();
        cliente.setNome("Lucas Leiva");
        cliente.setTelefone("(77) 998574120");
        cliente.setCpf("032.258.459-77");
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);
        ClienteRequestDTO dto = new ClienteRequestDTO();
        clienteService.criarCliente(dto);
        verify(clienteRepository).save(any(Cliente.class));
        }


    }


