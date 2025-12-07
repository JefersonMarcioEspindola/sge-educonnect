package repository;

import model.Professor;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProfessorRepository {
    private List<Professor> professores = new ArrayList<>();

    public void adicionar(Professor professor) {
        professores.add(professor);
    }

    public List<Professor> listarTodos() {
        return professores;
    }

    public Optional<Professor> buscarPorRegistro(String registro) {
        return professores.stream()
                .filter(p -> p.getRegistro().equals(registro))
                .findFirst();
    }

    // For Authentication
    public Optional<Professor> buscarPorLogin(String login) {
        return professores.stream()
                .filter(p -> p.getLogin() != null && p.getLogin().equals(login))
                .findFirst();
    }
}
