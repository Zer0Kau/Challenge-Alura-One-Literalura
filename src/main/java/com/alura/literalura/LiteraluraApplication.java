package com.alura.literalura;

import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	// Injetar seus repositórios e serviços
	@Autowired
	private LivroRepository livroRepository;
	@Autowired
	private AutorRepository autorRepository;
	// ...

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	private void exibirMenu() {
		System.out.println("\n--- Menu ---");
		System.out.println("1 - Buscar livro pelo título");
		System.out.println("2 - Listar livros registrados");
		System.out.println("3 - Listar autores registrados");
		System.out.println("4 - Listar autores vivos em um ano");
		System.out.println("5 - Listar livros por idioma");
		System.out.println("0 - Sair");
		System.out.print("Escolha uma opção: ");
	}

	@Override

	public void run(String... args) throws Exception {
		Scanner leitura = new Scanner(System.in);
		int opcao = -1;

		while (opcao != 0) {

			exibirMenu();
			opcao = leitura.nextInt();
			leitura.nextLine();

			switch (opcao) {
				case 1:
					buscarLivroPeloTitulo();
					break;
				case 2:
					listarLivrosRegistrados();
					break;
				case 3:
					listarAutoresRegistrados();
					break;
				case 4:
					listarAutoresVivosEmAno();
					break;
				case 5:
					listarLivrosPorIdioma();
					break;
				case 0:
					System.out.println("Saindo...");
					break;
				default:
					System.out.println("Opção inválida.");
			}
		}
	}

	private void buscarLivroPeloTitulo() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Digite o título do livro: ");
		String titulo = scanner.nextLine();
		var livro = livroRepository.findByTituloContainingIgnoreCase(titulo);
		if (livro.isEmpty()) {
			System.out.println("Livro não encontrado.");
		} else {
			livro.forEach(System.out::println);
		}
	}

	private void listarLivrosRegistrados() {
		var livros = livroRepository.findAll();
		if (livros.isEmpty()) {
			System.out.println("Nenhum livro cadastrado.");
		} else {
			livros.forEach(System.out::println);
		}
	}

	private void listarAutoresRegistrados() {
		var autores = autorRepository.findAll();
		if (autores.isEmpty()) {
			System.out.println("Nenhum autor cadastrado.");
		} else {
			autores.forEach(System.out::println);
		}
	}

	private void listarAutoresVivosEmAno() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Digite o ano: ");
		int ano = scanner.nextInt();
		scanner.nextLine();
		var autores = autorRepository.findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(ano, ano);
		if (autores.isEmpty()) {
			System.out.println("Nenhum autor vivo nesse ano.");
		} else {
			autores.forEach(System.out::println);
		}
	}

	private void listarLivrosPorIdioma() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Digite o idioma: ");
		String idioma = scanner.nextLine();
		var livros = livroRepository.findByIdiomaIgnoreCase(idioma);
		if (livros.isEmpty()) {
			System.out.println("Nenhum livro encontrado para esse idioma.");
		} else {
			livros.forEach(System.out::println);
		}
	}
}