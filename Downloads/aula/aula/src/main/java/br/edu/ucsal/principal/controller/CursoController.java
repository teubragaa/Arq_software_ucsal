package br.edu.ucsal.principal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ucsal.principal.modelo.Curso;

@RestController
public class CursoController {
	
	@GetMapping("/curso/salvar")
	public String salvar(String codigo, 
			String descricao) {
		Curso c = new Curso(codigo, descricao);
		String resposta = "Salvo com sucesso <br/>";
		resposta += "Cod : "+c.getCodigo()+"<br/>";
		resposta += "Desc: "+c.getDescricao()+"<br/>";
		return resposta;
	}

}
