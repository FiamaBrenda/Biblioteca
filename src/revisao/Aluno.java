package revisao;

public class Aluno extends Usuario{

	@Override
	public int getLimiteEmprestimos() {
		return 2;
	}

}
