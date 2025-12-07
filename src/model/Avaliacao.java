package model;

public class Avaliacao {
    private double nota;
    private String descricao;

    public Avaliacao(String descricao, double nota) {
        this.descricao = descricao;
        this.atribuirNota(nota);
    }

    public void atribuirNota(double valor) {
        if (valor < 0 || valor > 10) {
            System.out.println("Erro: Nota deve ser entre 0 e 10. Ajustando para 0.");
            this.nota = 0;
        } else {
            this.nota = valor;
        }
    }

    public double getNota() {
        return nota;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao + ": " + nota;
    }
}
