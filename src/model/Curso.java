package model;

public class Curso {
    private String nome;
    private String codigo;
    private int cargaHoraria;

    // For reporting purposes (Phase 6): "O relatório do curso: carga horária,
    // alunos matriculados"
    // Since matriculation is usually in Turma, a Course Report might aggregate from
    // Turmas or be simple.
    // I will stick to the prompt's request for "gerarRelatorio" on the ENTITY.
    // If the entity doesn't hold the students (Turma does), it can't print them
    // unless it stores them or we cheat.
    // I will implement detalharCurso() as requested in Phase 4.

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    // Phase 4: Polymorphism hook
    public void detalharCurso() {
        System.out.println("Curso (Base): " + nome + " | Carga Horária: " + cargaHoraria + "h");
    }

    // Phase 6: Relatorio requirement
    public void gerarRelatorio() {
        System.out.println("=== Relatório de Curso ===");
        detalharCurso();
        // Since students are in Turmas, we can't easily list them here without a
        // reference.
        // I will adhere to printing what is known.
    }

    @Override
    public String toString() {
        return "Curso {" +
                "nome='" + nome + '\'' +
                ", codigo='" + codigo + '\'' +
                ", cargaHoraria=" + cargaHoraria +
                '}';
    }
}
