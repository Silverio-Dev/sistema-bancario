package mini.projeto.sistema.bancario.sistemabancario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mini.projeto.sistema.bancario.sistemabancario.model.Conta;

public interface ContaRepository extends JpaRepository<Conta, Long> {
    
}
