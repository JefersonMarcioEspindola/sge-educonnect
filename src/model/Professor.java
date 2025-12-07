package model;

public class Professor extends Usuario implements Autenticacao {
    private String especialidade;
    private String registro;

    // Constructor Phase 1
    public Professor(String nome, String especialidade, String registro) {
        super(nome, null, null);
        this.especialidade = especialidade;
        this.registro = registro;
    }

    // Constructor Phase 5
    public Professor(String nome, String login, String senha, String especialidade, String registro) {
        super(nome, login, senha);
        this.especialidade = especialidade;
        this.registro = registro;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getRegistro() {
        return registro;
    }

    public void setRegistro(String registro) {
        this.registro = registro;
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login != null && this.login.equals(login) && this.senha != null && this.senha.equals(senha);
    }

    public void gerarRelatorio() {
        System.out.println("=== Relatório do Professor ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Especialidade: " + especialidade);
        System.out.println("Registro: " + registro);
        // Note: Turmas are managed in TurmaRepository.
    }

    @Override
    public String toString() {
        return "Professor {" +
                "nome='" + getNome() + '\'' +
                ", especialidade='" + especialidade + '\'' +
                ", registro='" + registro + '\'' +
                '}';
    }
}
