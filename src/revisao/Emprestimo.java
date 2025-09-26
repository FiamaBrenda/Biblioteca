package revisao;

import java.time.LocalDate;

public class Emprestimo {

	private int usuarioId;
	private int codigo;
	private LocalDate dataEmp;
	private LocalDate dataDev;

	public Emprestimo() {

	}

	public Emprestimo(int usuarioId, int codigo) {
		this.usuarioId = usuarioId;
		this.codigo = codigo;
		this.dataEmp = LocalDate.now();
		this.dataDev = dataEmp.plusDays(5);
		;
	}

	public int getUsuarioId() {
		return usuarioId;
	}

	public void setUsuarioId(int usuarioId) {
		this.usuarioId = usuarioId;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public LocalDate getDataEmp() {
		return dataEmp;
	}

	public LocalDate getDataDev() {
		return dataDev;
	}

}
