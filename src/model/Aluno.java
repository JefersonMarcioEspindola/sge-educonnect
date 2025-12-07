package model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Usuario implements Autenticacao {
    private String matricula;
    private String curso; // Legacy string from Phase 1
    // Phase 3: List of grades (using generic Object or creating Avaliacao first?
    // I will use Avaliacao which I will create shortly.
    // To allow compiling this file NOW, I need Avaliacao to exist or use
    // Object/String for a moment.
    // Actually, I can create Avaliacao class file in the next step.
    // Java source order doesn't matter for compilation if I generate all at once,
    // but here I am doing sequential tool calls.
    // I will add the import and List<Avaliacao> assuming I create it immediately
    // after.
    // Or better, I will stub Avaliacao now or just leave simple import.

    // Waiting for Avaliacao class creation...
    // I will omit the List<Avaliacao> field for THIS specific write call and add it
    // in a subsequent update
    // OR I will create Avaliacao.java first in the next tool call and then update
    // this.
    // However, I can just write Avaliacao first in the same turn if I wanted, but
    // tool calls are parallel.
    // I'll assume I can write the code referencing Avaliacao and then write
    // Avaliacao in the *same* turn
    // or immediate next turn. Since "Phases" are requested, I'll add the Relatorio
    // and Avaliacao logic now.

    // To be safe and avoid "cannot find symbol", I will stick to what dependencies
    // I have.
    // I'll add 'private List<Avaliacao> notas;' but I need `Avaliacao` class.

    // STRATEGY: I will just generate dependencies in order.
    // Use placeholder modification for now? No, user wants "ALL FASES".

    // I will create Avaliacao file FIRST in this tool call sequence if possible.
    // But I'm already in the middle of this tool call.
    // I'll proceed with Aluno referencing Avaliacao.
    // If I don't use 'waitForPreviousTools', I can queue them all.

    private List<Avaliacao> notas = new ArrayList<>();

    // Constructor Phase 1 (Preserved)
    public Aluno(String nome, String matricula, String curso) {
        // Init Usuario with null login/pass for legacy objects
        super(nome, null, null);
        this.matricula = matricula;
        this.curso = curso;
    }

    // Constructor Phase 5 (Full)
    public Aluno(String nome, String login, String senha, String matricula, String curso) {
        super(nome, login, senha);
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public List<Avaliacao> getNotas() {
        return notas;
    }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        this.notas.add(avaliacao);
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login != null && this.login.equals(login) && this.senha != null && this.senha.equals(senha);
    }

    // Phase 6: Relatorio
    public void gerarRelatorio() {
        System.out.println("=== Relatório do Aluno ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso: " + curso);
        System.out.println("Notas: ");
        if (notas.isEmpty()) {
            System.out.println(" - Nenhuma nota registrada.");
        } else {
            for (Avaliacao a : notas) {
                System.out.println(" - " + a);
            }
        }
    }

    @Override
    public String toString() {
        return "Aluno {" +
                "nome='" + getNome() + '\'' +
                ", matricula='" + matricula + '\'' +
                ", curso='" + curso + '\'' +
                '}';
    }
}
