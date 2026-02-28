package Teste;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Entidades.Alunos;

class AlunosTeste {

	@Test
	void AlunoAprovado() {
		Alunos a = new Alunos();
		a.nota1 = 7.0;
		a.nota2 = 8.0;
		a.nota3 = 6.0;
		a.nota4 = 9.0;
		
		assertTrue(a.notafinal() >= 6.0)
	}

}
