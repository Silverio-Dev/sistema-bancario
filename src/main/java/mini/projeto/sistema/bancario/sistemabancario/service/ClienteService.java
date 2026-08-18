package mini.projeto.sistema.bancario.sistemabancario.service;

import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import mini.projeto.sistema.bancario.sistemabancario.dto.ClienteRequestDTO;
import mini.projeto.sistema.bancario.sistemabancario.dto.ClienteResponseDTO;
import mini.projeto.sistema.bancario.sistemabancario.exception.RecursoNaoEncontradoException;
import mini.projeto.sistema.bancario.sistemabancario.model.Cliente;
import mini.projeto.sistema.bancario.sistemabancario.repository.ClienteRepository;

@Service
@RequiredArgsConstructor
public class ClienteService {
    
    private final ClienteRepository clienteRepository;


      public List<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    public List<Cliente> criar(List<Cliente> clientes) {
        return clienteRepository.saveAll(clientes);
    }

    public ClienteResponseDTO criarCliente(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setCpf(dto.getCpf());
        cliente.setTelefone(dto.getTelefone());
        Cliente clientesalvo = clienteRepository.save(cliente);
        ClienteResponseDTO resposta = new ClienteResponseDTO();
        resposta.setNome(clientesalvo.getNome());
        resposta.setCpf(clientesalvo.getCpf());
        resposta.setTelefone(clientesalvo.getTelefone());
        return resposta;
    }

    public Cliente buscarPorid(UUID id) {
        return clienteRepository.findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não foi encontrado."));
    }

    public void deletar(UUID id) {
         clienteRepository.findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente nao foi encontrado."));
        clienteRepository.deleteById(id);
    }
}
