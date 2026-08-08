package com.br.controleFinanceiro.Razao.repository;

import com.br.controleFinanceiro.Razao.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity,UUID > {
    boolean existsByEmail(String email);
}
