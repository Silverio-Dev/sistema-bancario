package mini.projeto.sistema.bancario.sistemabancario.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mini.projeto.sistema.bancario.sistemabancario.dto.ClienteRequestDTO;
import mini.projeto.sistema.bancario.sistemabancario.dto.ClienteResponseDTO;
import mini.projeto.sistema.bancario.sistemabancario.model.Cliente;
import mini.projeto.sistema.bancario.sistemabancario.service.ClienteService;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {
    
        private final ClienteService clienteService;
    
    @GetMapping
    public List<Cliente> buscartodos(){
        return clienteService.buscarTodos();
    }
    
    @GetMapping("/{id}")
    public Cliente buscarCliente(@PathVariable UUID id) {
        return clienteService.buscarPorid(id);

    }

    @PostMapping("/lista")
    public List<Cliente> criar(@RequestBody List<Cliente> clientes) {
        return clienteService.criar(clientes);
    }

    @PostMapping
    public ClienteResponseDTO criarCliente(@Valid @RequestBody ClienteRequestDTO dto) {
        return clienteService.criarCliente(dto);
    }


    @DeleteMapping("/{id}")
    public String deletar(@PathVariable UUID id) {
            clienteService.deletar(id);
            return "Cliente deletado com sucesso!!";
    }

}
