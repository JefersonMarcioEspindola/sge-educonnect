package ui;

import model.*;
import service.*;

import java.util.Scanner;

public class Menu {
    private AlunoService alunoService;
    private ProfessorService professorService;
    private CursoService cursoService;
    private TurmaService turmaService;
    private Scanner scanner;

    public Menu(AlunoService alunoService, ProfessorService professorService, CursoService cursoService,
            TurmaService turmaService) {
        this.alunoService = alunoService;
        this.professorService = professorService;
        this.cursoService = cursoService;
        this.turmaService = turmaService;
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {
        while (true) {
            System.out.println("\n=== SGE - Sistema de Gestão Educacional ===");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Cadastrar Professor");
            System.out.println("3. Cadastrar Curso");
            System.out.println("4. Criar Turma");
            System.out.println("5. Matricular Aluno na Turma");
            System.out.println("6. Registrar Avaliação");
            System.out.println("7. Gerar Relatórios");
            System.out.println("8. Listar Entidades");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    cadastrarProfessor();
                    break;
                case 3:
                    cadastrarCurso();
                    break;
                case 4:
                    criarTurma();
                    break;
                case 5:
                    matricularAluno();
                    break;
                case 6:
                    registrarAvaliacao();
                    break;
                case 7:
                    menuRelatorios();
                    break;
                case 8:
                    listarEntidades();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private void cadastrarAluno() {
        System.out.println("\n--- Cadastro de Aluno ---");
        System.out.print("Nome: ");
        String nome = lerTexto();
        System.out.print("Matrícula: ");
        String matricula = lerTexto();
        System.out.print("Curso de Interesse (Texto): ");
        String curso = lerTexto();

        System.out.print("Login: ");
        String login = lerTexto();
        System.out.print("Senha: ");
        String senha = lerTexto();

        Aluno aluno = new Aluno(nome, login, senha, matricula, curso);
        alunoService.cadastrarAluno(aluno);
        System.out.println("Aluno cadastrado com sucesso!");
    }

    private void cadastrarProfessor() {
        System.out.println("\n--- Cadastro de Professor ---");
        System.out.print("Nome: ");
        String nome = lerTexto();
        System.out.print("Especialidade: ");
        String esp = lerTexto();
        System.out.print("Registro: ");
        String reg = lerTexto();

        System.out.print("Login: ");
        String login = lerTexto();
        System.out.print("Senha: ");
        String senha = lerTexto();

        Professor prof = new Professor(nome, login, senha, esp, reg);
        professorService.cadastrarProfessor(prof);
        System.out.println("Professor cadastrado com sucesso!");
    }

    private void cadastrarCurso() {
        System.out.println("\n--- Cadastro de Curso ---");
        System.out.println("Tipo de Curso: 1-Presencial, 2-EAD");
        int tipo = lerInteiro();

        System.out.print("Nome: ");
        String nome = lerTexto();
        System.out.print("Código: ");
        String codigo = lerTexto();
        System.out.print("Carga Horária: ");
        int ch = lerInteiro();

        Curso cursoVal = null;
        if (tipo == 1) {
            System.out.print("Sala: ");
            String sala = lerTexto();
            cursoVal = new CursoPresencial(nome, codigo, ch, sala);
        } else if (tipo == 2) {
            System.out.print("Plataforma: ");
            String plat = lerTexto();
            cursoVal = new CursoEAD(nome, codigo, ch, plat);
        } else {
            // Default or Error? Prompt says "Modificar menu final para permitir escolher".
            // I'll default to base Curso if invalid or Presencial.
            System.out.println("Tipo inválido, criando curso genérico.");
            cursoVal = new Curso(nome, codigo, ch);
        }

        cursoService.cadastrarCurso(cursoVal);
        System.out.println("Curso cadastrado com sucesso!");
    }

    private void criarTurma() {
        System.out.println("\n--- Criar Turma ---");
        System.out.print("Código da Turma: ");
        String codTurma = lerTexto();

        System.out.print("Registro do Professor: ");
        String regProf = lerTexto();
        Professor prof = professorService.buscarPorRegistro(regProf);
        if (prof == null) {
            System.out.println("Professor não encontrado!");
            return;
        }

        System.out.print("Código do Curso: ");
        String codCurso = lerTexto();
        Curso curso = cursoService.buscarPorCodigo(codCurso);
        if (curso == null) {
            System.out.println("Curso não encontrado!");
            return;
        }

        Turma turma = new Turma(codTurma, prof, curso);
        turmaService.criarTurma(turma);
        System.out.println("Turma criada com sucesso!");
    }

    private void matricularAluno() {
        System.out.println("\n--- Matricular Aluno ---");
        System.out.print("Código da Turma: ");
        String codTurma = lerTexto();
        System.out.print("Matrícula do Aluno: ");
        String matAluno = lerTexto();

        Aluno aluno = alunoService.buscarPorMatricula(matAluno);
        if (aluno == null) {
            System.out.println("Aluno não encontrado.");
            return;
        }

        boolean ok = turmaService.matricularAluno(codTurma, aluno);
        if (ok) {
            System.out.println("Aluno matriculado!");
        } else {
            System.out.println("Erro ao matricular (Turma não encontrada ou erro interno).");
        }
    }

    private void registrarAvaliacao() {
        System.out.println("\n--- Registrar Avaliação ---");
        System.out.print("Código da Turma: ");
        String codTurma = lerTexto();
        System.out.print("Matrícula do Aluno: ");
        String matAluno = lerTexto();
        System.out.print("Descrição (Ex: Prova 1): ");
        String desc = lerTexto();
        System.out.print("Nota (0-10): ");
        double nota = lerDouble(); // Need a helper for double

        boolean ok = turmaService.atribuirNota(codTurma, matAluno, nota, desc);
        if (ok) {
            System.out.println("Nota registrada!");
        } else {
            System.out.println("Erro ao registrar nota.");
        }
    }

    private void menuRelatorios() {
        System.out.println("\n--- Relatórios ---");
        System.out.println("1. Alunos");
        System.out.println("2. Professores");
        System.out.println("3. Cursos");
        System.out.println("4. Turmas (Detalhado)");
        int op = lerInteiro();

        switch (op) {
            case 1:
                for (Aluno a : alunoService.listarAlunos())
                    a.gerarRelatorio();
                break;
            case 2:
                for (Professor p : professorService.listarProfessores())
                    p.gerarRelatorio();
                break;
            case 3:
                for (Curso c : cursoService.listarCursos())
                    c.gerarRelatorio();
                break;
            case 4:
                for (Turma t : turmaService.listarTurmas())
                    t.gerarRelatorio();
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    private void listarEntidades() {
        System.out.println("\n--- Listagem Simples ---");
        System.out.println("Alunos: " + alunoService.listarAlunos().size());
        System.out.println("Professores: " + professorService.listarProfessores().size());
        System.out.println("Cursos: " + cursoService.listarCursos().size());
        System.out.println("Turmas: " + turmaService.listarTurmas().size());
    }

    // Helpers
    private String lerTexto() {
        return scanner.nextLine();
    }

    private int lerInteiro() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private double lerDouble() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }
}
