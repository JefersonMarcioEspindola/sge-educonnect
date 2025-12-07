package repository;

import model.Curso;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CursoRepository {
    private List<Curso> cursos = new ArrayList<>();

    public void adicionar(Curso curso) {
        cursos.add(curso);
    }

    public List<Curso> listarTodos() {
        return cursos;
    }

    public Optional<Curso> buscarPorCodigo(String codigo) {
        return cursos.stream()
                .filter(c -> c.getCodigo().equals(codigo))
                .findFirst();
    }
}
