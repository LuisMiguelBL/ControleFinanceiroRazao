package com.br.controleFinanceiro.Razao.service;

import com.br.controleFinanceiro.Razao.entity.UsuarioEntity;
import com.br.controleFinanceiro.Razao.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;

    public void salvar(UsuarioEntity usuario){
        repository.save(usuario);
    }
}
