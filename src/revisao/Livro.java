package revisao;

public class Livro implements Imprestavel {

	private int isbn;
	private String titulo;
	private String autor;
	private Status status;

	public Livro(int isbn, String titulo, String autor, Status status) {
		this.isbn = isbn;
		this.titulo = titulo;
		this.autor = autor;
		this.status = status;
	}

	public Livro() {

	}

	public int getIsbn() {
		return isbn;
	}

	public void setIsbn(int isbn) {
		this.isbn = isbn;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}
	
	public void emprestar() {
		this.status = status.EMPRESTADO;
	}

	public void devolver() {
		this.status = status.DISPONIVEL;
	}

	@Override
	public void emprestar(Usuario u) {
		System.out.println("Livro Disponivel");
		
	}

}
