package revisao;

import java.util.List;

public class Biblioteca {

	private List<Livro> lista;

	public void adicionarLivro(Livro l) {
		lista.add(l);
	}

	public void emprestarLivro(Usuario u, String codigo) {

		for (Livro livro : lista) {

			if (livro.getIsbn() == Integer.valueOf(codigo) && livro.getStatus() == Status.DISPONIVEL) {
				livro.emprestar();
				Emprestimo emp = new Emprestimo(u.getId(), livro.getIsbn());
				System.out.println("Livro emprestado com sucesso!!");
			} else {
				System.out.println("Livro indisponivel");
			}
		}

	}

	public void devolverLivro(Usuario u, String codigo) {

		for (Livro livro : lista) {

			if (livro.getIsbn() == Integer.valueOf(codigo) && livro.getStatus() == Status.DISPONIVEL) {
				livro.emprestar();
				Emprestimo emp = new Emprestimo(u.getId(), livro.getIsbn());
				System.out.println("Livro emprestado com sucesso!!");
			} else {
				System.out.println("Livro indisponivel");
			}
		}

	}

}
