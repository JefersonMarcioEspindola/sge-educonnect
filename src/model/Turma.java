package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> alunos;

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.alunos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void adicionarAluno(Aluno aluno) {
        this.alunos.add(aluno);
    }

    public void removerAluno(Aluno aluno) {
        this.alunos.remove(aluno);
    }

    // Check if aluno is in turma
    public boolean temAluno(Aluno aluno) {
        return this.alunos.contains(aluno);
    }

    public void resumo() {
        System.out.println("=== Resumo da Turma: " + codigo + " ===");
        System.out.println("Curso: " + (curso != null ? curso.getNome() : "N/A"));
        System.out.println("Professor: " + (professor != null ? professor.getNome() : "N/A"));
        System.out.println("Total de Alunos: " + alunos.size());
        for (Aluno a : alunos) {
            System.out.println(" - " + a.getNome() + " (" + a.getMatricula() + ")");
        }
    }

    public void gerarRelatorio() {
        resumo();
    }

    @Override
    public String toString() {
        return "Turma " + codigo + " [Curso=" + (curso != null ? curso.getNome() : "null") + "]";
    }
}
