package br.com.projeto_api.projeto_api.repository;

import br.com.projeto_api.projeto_api.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContaRepository extends JpaRepository<Conta, Long> {}
