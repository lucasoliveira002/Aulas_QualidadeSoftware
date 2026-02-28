package Aplicacao;
import java.util.Locale;
import java.util.Scanner;
import Entidades.Alunos;
public class programa {
	public static void main(String[] args){
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Alunos alunos = new Alunos();
		System.out.print("Digite o nome do aluno: ");
		alunos.nome = sc.nextLine();
		
		System.out.print("Digite a primeira nota: ");
		alunos.nota1 = sc.nextDouble();
		System.out.print("Digite a segunda nota: ");
		alunos.nota2 = sc.nextDouble();
		System.out.print("Digite a terceira nota: ");
		alunos.nota3 = sc.nextDouble();
		System.out.print("Digite a quarta nota: ");
		alunos.nota4 = sc.nextDouble();
		
		System.out.printf("FINAL GRADE: %.2f%n", alunos.notafinal());
		if (alunos.notafinal() < 6.0) {
			System.out.println("REPROVADO");
			System.out.printf("PONTOS %.2f FALTANTES%n", alunos.pontosfaltantes());
		}
		else {
			System.out.println("APROVADO");
		}
		sc.close();
	}
}