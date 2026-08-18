package mini.projeto.sistema.bancario.sistemabancario.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import mini.projeto.sistema.bancario.sistemabancario.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, UUID>{
    
}
