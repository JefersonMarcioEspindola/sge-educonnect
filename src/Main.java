import model.*;
import repository.*;
import service.*;
import ui.Menu;

public class Main {
    public static void main(String[] args) {
        // Inicialização de Repositórios
        AlunoRepository alunoRepo = new AlunoRepository();
        ProfessorRepository profRepo = new ProfessorRepository();
        CursoRepository cursoRepo = new CursoRepository();
        TurmaRepository turmaRepo = new TurmaRepository();

        // Inicialização de Services
        AlunoService alunoService = new AlunoService(alunoRepo);
        ProfessorService professorService = new ProfessorService(profRepo);
        CursoService cursoService = new CursoService(cursoRepo);
        TurmaService turmaService = new TurmaService(turmaRepo);

        // Dados Iniciais (Para demonstrar funcionalidade e "não quebrar a Fase 1")
        // Fase 1 cria objetos na main. Vou criar e adicionar aos repositórios.
        System.out.println("=== Inicializando Sistema (Carregando dados da Fase 1...) ===");

        Curso cursoADS = new Curso("Análise e Desenvolvimento de Sistemas", "ADS-101", 2000);
        cursoRepo.adicionar(cursoADS);

        Professor professorJoao = new Professor("João Silva", "Programação Orientada a Objetos", "PROF-001");
        // Update: Professor needs login/pass if using new constructor,
        // but Fase 1 constructor Professor(nome, esp, reg) is preserved and sets null
        // auth.
        // It works perfectly.
        profRepo.adicionar(professorJoao);

        Aluno alunoMaria = new Aluno("Maria Souza", "2025001", "Análise e Desenvolvimento de Sistemas");
        alunoRepo.adicionar(alunoMaria);

        // Iniciando Menu
        Menu menu = new Menu(alunoService, professorService, cursoService, turmaService);
        menu.exibirMenu();
    }
}
