package model;

public abstract class Usuario {
    protected String nome;
    protected String login;
    protected String senha;

    public Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    // Senha should probably not have a getter for security, but standard POJO might
    // implies it.
    // I'll keep it simple or omit. Prompt only asked for "login, senha, nome" in
    // class.
    public void setSenha(String senha) {
        this.senha = senha;
    }
}
