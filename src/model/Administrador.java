package model;

public class Administrador extends Usuario implements Autenticacao {

    public Administrador(String nome, String login, String senha) {
        super(nome, login, senha);
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login != null && this.login.equals(login) && this.senha != null && this.senha.equals(senha);
    }

    public void gerarRelatorio() {
        System.out.println("=== Relatório de Administrador ===");
        System.out.println("Admin: " + getNome());
    }
}
