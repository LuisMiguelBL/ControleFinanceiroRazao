package com.br.controleFinanceiro.Razao.service;

import com.br.controleFinanceiro.Razao.dto.RegisterRequestDTO;
import com.br.controleFinanceiro.Razao.dto.RegisterResponseDTO;
import com.br.controleFinanceiro.Razao.entity.UsuarioEntity;
import com.br.controleFinanceiro.Razao.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public RegisterResponseDTO registrar(RegisterRequestDTO dto){
        if(repository.existsByEmail(dto.email())){
            throw new RuntimeException("Email já cadastrado");
        }
        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(passwordEncoder.encode(dto.senha()));
        UsuarioEntity salvo = repository.save(usuario);
        return new RegisterResponseDTO(salvo.getId(),salvo.getNome(),salvo.getEmail(),salvo.getDataCriacao());
    }

}
