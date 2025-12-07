package service;

import model.Aluno;
import repository.AlunoRepository;

import java.util.List;
import java.util.Optional;

public class AlunoService {
    private AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public void cadastrarAluno(Aluno aluno) {
        repository.adicionar(aluno);
    }

    public List<Aluno> listarAlunos() {
        return repository.listarTodos();
    }

    public Aluno buscarPorMatricula(String matricula) {
        return repository.buscarPorMatricula(matricula).orElse(null);
    }

    public Aluno autenticar(String login, String senha) {
        Optional<Aluno> alunoOpt = repository.buscarPorLogin(login);
        if (alunoOpt.isPresent()) {
            Aluno aluno = alunoOpt.get();
            if (aluno.autenticar(login, senha)) {
                return aluno;
            }
        }
        return null;
    }
}
