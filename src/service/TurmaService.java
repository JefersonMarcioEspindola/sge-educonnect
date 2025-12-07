package service;

import model.Aluno;
import model.Avaliacao;
import model.Turma;
import repository.TurmaRepository;

import java.util.List;

public class TurmaService {
    private TurmaRepository repository;

    public TurmaService(TurmaRepository repository) {
        this.repository = repository;
    }

    public void criarTurma(Turma turma) {
        repository.adicionar(turma);
    }

    public List<Turma> listarTurmas() {
        return repository.listarTodas();
    }

    public Turma buscarPorCodigo(String codigo) {
        return repository.buscarPorCodigo(codigo).orElse(null);
    }

    public boolean matricularAluno(String codigoTurma, Aluno aluno) {
        Turma turma = buscarPorCodigo(codigoTurma);
        if (turma != null && aluno != null) {
            turma.adicionarAluno(aluno);
            return true;
        }
        return false;
    }

    // Logic for Phase 3: Atribuir avaliacao for an aluno in a turma
    // But evaluations are stored in Aluno class directly in my current design
    // (Phase 5 edit).
    // So this service is just a helper or the UI calls Aluno.addAvaliacao directly.
    // However, prompt said "Associar avaliações a alunos dentro das turmas".
    // I already added a generic list of grades to Aluno.
    // I will add a helper here to find student in turma and add grade.
    public boolean atribuirNota(String codigoTurma, String matriculaAluno, double nota, String descricao) {
        Turma turma = buscarPorCodigo(codigoTurma);
        if (turma != null) {
            for (Aluno a : turma.getAlunos()) {
                if (a.getMatricula().equals(matriculaAluno)) {
                    Avaliacao av = new Avaliacao(descricao, nota);
                    a.adicionarAvaliacao(av);
                    return true;
                }
            }
        }
        return false;
    }
}
