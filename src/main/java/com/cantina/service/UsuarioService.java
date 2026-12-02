package com.cantina.service;

import com.cantina.dto.*;
import com.cantina.exceptions.LoginInvalidoException;
import com.cantina.exceptions.RegistroDuplicadoException;
import com.cantina.exceptions.UsuarioNotFoundException;
import com.cantina.model.Pedido;
import com.cantina.model.Produto;
import com.cantina.model.Usuario;
import com.cantina.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<UsuarioResponseDTO> listarUsuarios() {
        return usuarioRepository.findAll().stream().map(this::toDto).toList();
    }

    public UsuarioResponseDTO listarUsuarioPorId(Long id) {
        return toDto(usuarioRepository.findById(id).orElseThrow(() -> new UsuarioNotFoundException(id)));
    }

    public void deletarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new UsuarioNotFoundException(id);
        }
        usuarioRepository.deleteById(id);
    }

    public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO usuario) {
        if (usuarioRepository.existsByEmailIgnoreCase(usuario.email())) {
            throw new RegistroDuplicadoException("Já existe um usuário com este e-mail");
        }

        if (usuarioRepository.existsByCpf(usuario.cpf())) {
            throw new RegistroDuplicadoException("Já existe um usuário com este CPF");
        }

        Usuario usuario1 = new Usuario();
        usuario1.setCpf(usuario.cpf());
        usuario1.setNome(usuario.nome());
        usuario1.setEmail(usuario.email().trim().toLowerCase());
        usuario1.setSenha(usuario.senha());

        return toDto(usuarioRepository.save(usuario1));
    }

    public UsuarioResponseDTO atualizarUsuario(Long id, UsuarioRequestDTO usuario) {
        Usuario usuario1 = usuarioRepository.findById(id).orElseThrow(() -> new UsuarioNotFoundException(id));

        if (usuarioRepository.existsByEmailIgnoreCaseAndIdNot(usuario.email(), id)) {
            throw new RegistroDuplicadoException("Já existe outro usuário com este e-mail");
        }

        if (usuarioRepository.existsByCpfAndIdNot(usuario.cpf(), id)) {
            throw new RegistroDuplicadoException("Já existe outro usuário com este CPF");
        }

        usuario1.setCpf(usuario.cpf());
        usuario1.setNome(usuario.nome());
        usuario1.setEmail(usuario.email().trim().toLowerCase());
        usuario1.setSenha(usuario.senha());

        return toDto(usuarioRepository.save(usuario1));
    }

    public UsuarioResponseDTO login(LoginRequestDTO login) {
        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(login.email())
                .orElseThrow(LoginInvalidoException::new);

        if (!usuario.getSenha().equals(login.senha())) {
            throw new LoginInvalidoException();
        }

        return toDto(usuario);
    }

    public void redefinirSenha(EsqueceuSenhaRequestDTO dto) {
        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(dto.email())
                .orElseThrow(() -> new UsuarioNotFoundException(dto.email()));

        usuario.setSenha(dto.novaSenha());
        usuarioRepository.save(usuario);
    }

    private UsuarioResponseDTO toDto(Usuario usuario) {
        List<PedidoResponseUsuarioDTO> pedidos = Optional.ofNullable(usuario.getPedidos())
                .orElse(Collections.emptyList())
                .stream()
                .filter(Objects::nonNull)
                .map(this::toDtoPedido)
                .toList();

        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                pedidos
        );
    }


    private PedidoResponseUsuarioDTO toDtoPedido(Pedido pedido) {
        List<ItemPedidoDTO> itens = pedido.getProdutos().stream()
                .collect(Collectors.groupingBy(Produto::getNome, Collectors.counting()))
                .entrySet().stream()
                .map(e -> new ItemPedidoDTO(e.getKey(), BigInteger.valueOf(e.getValue())))
                .toList();

        return new PedidoResponseUsuarioDTO(
                pedido.getId(),
                itens,
                pedido.getDataPedido(),
                pedido.getTotal()
        );
    }
}