package com.login.exemplo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.login.exemplo.dto.UsuarioRequestDTO;
import com.login.exemplo.dto.UsuarioResponseDTO;
import com.login.exemplo.entity.Usuario;
import com.login.exemplo.repositories.UsuarioRepository;

import jakarta.validation.Valid;

@Service
public class UsuarioService {

	private final UsuarioRepository usuarioRepository;

	public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

//	public String  deletar1( int id) {
//	if (usuarioRepository.existsById(id);
//		usuarioRepository.deleteById(id);
//		return ("Excluído com sucesso");
//	}else
//
//	{
//		return "Esse ID não existe";
//	}}

	public UsuarioResponseDTO saveUser(UsuarioRequestDTO usuarioRequestDTO) {
		Usuario usuario = new Usuario(usuarioRequestDTO.getName(), usuarioRequestDTO.getEmail(),
				usuarioRequestDTO.getPassword());
		usuarioRepository.save(usuario);
		UsuarioResponseDTO user = new UsuarioResponseDTO(usuario);
		return user;

	}

	/// ctrl c + ctrl v ///

//	public String login (UsuarioRequestDTO user)
//		Usuario findUser = usuarioRepository.findByEmail(user.getEmail());
//		if (findUser == null) {
//		
//		} else {
//			if (!findUser.getPassword().equals(user.getPassword())) {
//				return ResponseEntity.ok("Senha incorreta");
//
//			} else {
//
//				return ResponseEntity.ok("Logado com sucesso");
//
//			}
//		}
//	}

//	public List<UsuarioResponseDTO> listarUsuarios1() {
//		List<Usuario> usuarios = usuarioRepository.findAll();
//		List<UsuarioResponseDTO> listaDeUsuarios = usuarios.stream().map(UsuarioResponseDTO::null);
////		for (Usuario usuario : usuarios) {
////			listaDeUsuarios.add(new UsuarioResponseDTO(usuario));
////		}
//		return listaDeUsuarios;
//	}
//
//	public UsuarioResponseDTO<Usuario> usuarioPorId(@PathVariable int id) {
//		return usuarioRepository.findById(id);
//
//	}

	public String atualizar(int id, UsuarioRequestDTO novoUsuario) {
		Optional<Usuario> UsuarioExistente = usuarioRepository.findById(id);

		if (UsuarioExistente.isPresent()) {
			Usuario usuario = UsuarioExistente.get();
			usuario.setName(novoUsuario.getName());
			usuario.setPassword(novoUsuario.getPassword());
			usuarioRepository.save(usuario);
			return usuario.toString();
		} else {
			return "Esse ID não existe";
		}
	}
}