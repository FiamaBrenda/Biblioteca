package revisao;

public class Professor extends Usuario{

	@Override
	public int getLimiteEmprestimos() {
		return 5;
	}

}
