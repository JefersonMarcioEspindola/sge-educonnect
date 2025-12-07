package repository;

import model.Aluno;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AlunoRepository {
    private List<Aluno> alunos = new ArrayList<>();

    public void adicionar(Aluno aluno) {
        alunos.add(aluno);
    }

    public List<Aluno> listarTodos() {
        return alunos;
    }

    public Optional<Aluno> buscarPorMatricula(String matricula) {
        return alunos.stream()
                .filter(a -> a.getMatricula().equals(matricula))
                .findFirst();
    }

    // For Authentication
    public Optional<Aluno> buscarPorLogin(String login) {
        return alunos.stream()
                .filter(a -> a.getLogin() != null && a.getLogin().equals(login))
                .findFirst();
    }
}
