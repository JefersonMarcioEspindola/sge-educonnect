package repository;

import model.Turma;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TurmaRepository {
    private List<Turma> turmas = new ArrayList<>();

    public void adicionar(Turma turma) {
        turmas.add(turma);
    }

    public List<Turma> listarTodas() {
        return turmas;
    }

    public Optional<Turma> buscarPorCodigo(String codigo) {
        return turmas.stream()
                .filter(t -> t.getCodigo().equals(codigo))
                .findFirst();
    }
}
