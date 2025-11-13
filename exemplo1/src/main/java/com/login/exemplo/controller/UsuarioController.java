//package com.login.exemplo.controller;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.login.exemplo.dto.UsuarioRequestDTO;
//import com.login.exemplo.dto.UsuarioResponseDTO;
//import com.login.exemplo.entity.Usuario;
//import com.login.exemplo.service.UsuarioService;
//
//import jakarta.validation.Valid;
//
//@RestController
//@RequestMapping("/usuario")
//@CrossOrigin(origins = "*")
//public class UsuarioController {
//
////	@Autowired
////	UsuarioService usuarioService;
//
////	@PostMapping(value = "/cadastro")
////	public ResponseEntity<?> saveUser(@Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
////		return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.saveUser(usuarioRequestDTO));
////
////	//}
//
////	@PostMapping(value = "/login")
////	public ResponseEntity<?> login(@Valid @RequestBody UsuarioRequestDTO user) {
////		Usuario findUser = usuarioRepository.findByEmail(user.getEmail());
////		if (findUser == null) {
////			return ResponseEntity.ok("Usuario não encontrado");
////		} else {
////			if (!findUser.getPassword().equals(user.getPassword())) {
////				return ResponseEntity.ok("Senha incorreta");
////
////			} else {
////
////				return ResponseEntity.ok("Logado com sucesso");
////
////			}
////		}
////	}
//
////	@GetMapping(value = "listar/Fiama")
////	public List<UsuarioResponseDTO> listarUsuarios1() {
////		List<Usuario> usuarios = usuarioRepository.findAll();
////		List<UsuarioResponseDTO> listaDeUsuarios = new ArrayList<>();
////		for (Usuario usuario : usuarios) {
////			listaDeUsuarios.add(new UsuarioResponseDTO(usuario));
////		}
////		return listaDeUsuarios;
////	}
////
////	@GetMapping(value = "{id}")
////	public Optional<Usuario> usuarioPorId(@PathVariable int id) {
////		return usuarioRepository.findById(id);
////
////	}
//
////	@DeleteMapping("apagar/{id}")
////	public ResponseEntity<?> deletar(@PathVariable int id) {
////		return ResponseEntity.ok(usuarioService.deletar1(id)) ;
////
////			
////		}}
//
//	//@PutMapping ();