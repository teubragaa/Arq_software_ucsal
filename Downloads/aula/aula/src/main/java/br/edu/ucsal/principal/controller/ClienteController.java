package br.edu.ucsal.principal.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ucsal.principal.modelo.Cliente;

@RestController
public class ClienteController {
	
	@PostMapping("/cliente/salvar")
	public String salvarCliente(String id, 
			String nome) {
		Cliente c = new Cliente (id, nome);
		return "cliente salvo com sucesso";
	}
}
