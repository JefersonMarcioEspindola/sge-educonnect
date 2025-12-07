package service;

import model.Professor;
import repository.ProfessorRepository;

import java.util.List;
import java.util.Optional;

public class ProfessorService {
    private ProfessorRepository repository;

    public ProfessorService(ProfessorRepository repository) {
        this.repository = repository;
    }

    public void cadastrarProfessor(Professor professor) {
        repository.adicionar(professor);
    }

    public List<Professor> listarProfessores() {
        return repository.listarTodos();
    }

    public Professor buscarPorRegistro(String registro) {
        return repository.buscarPorRegistro(registro).orElse(null);
    }

    public Professor autenticar(String login, String senha) {
        Optional<Professor> profOpt = repository.buscarPorLogin(login);
        if (profOpt.isPresent()) {
            Professor prof = profOpt.get();
            if (prof.autenticar(login, senha)) {
                return prof;
            }
        }
        return null;
    }
}
