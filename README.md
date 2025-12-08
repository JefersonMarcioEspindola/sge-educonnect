# SGE - EduConnect

## Sobre o Projeto
Este é um projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos em Java. O desafio proposto foi criar um Sistema de Gestão Educacional (SGE) funcional, aplicando conceitos progressivos de engenharia de software e POO.

O objetivo principal foi simular um ambiente real de desenvolvimento, evoluindo o sistema através de fases distintas, desde a lógica básica até uma arquitetura robusta e escalável.

## Fases do Desenvolvimento

O projeto foi estruturado em três grandes fases, cada uma focada em competências específicas:

### 🎓 Fase 1: Fundamentos
Nesta etapa inicial, o foco foi estabelecer as entidades principais e a lógica básica.
- **Entidades**: Criação das classes fundamentais `Aluno`, `Professor` e `Curso`.
- **Lógica**: Implementação de cadastro simples e manipulação de dados em memória.
- **Conceitos**: Uso de construtores, encapsulamento (getters/setters) e tipos primitivos.

### 🏗️ Fase 2: Arquitetura e Evolução
A segunda fase introduziu complexidade estrutural e refinamento do modelo de dados.
- **Arquitetura em Camadas**: Separação de responsabilidades em pacotes:
  - `model`: As entidades do domínio.
  - `repository`: Gestão de dados (simulando persistência em memória).
  - `service`: Regras de negócio.
  - `ui`: Interação com o usuário.
- **Herança e Polimorfismo**: Introdução da classe base `Usuario` para `Aluno` e `Professor`.
- **Novas Classes**: Inclusão de `Turma` e `Avaliacao` para enriquecer o domínio acadêmico.
- **Interfaces**: Uso de contratos para padronizar operações.

### 🚀 Fase Final: Integração e Interface
A fase final consolidou todo o trabalho em uma aplicação coesa e interativa.
- **Menu Interativo**: Desenvolvimento de uma interface via terminal (CLI) robusta para navegação.
- **Fluxos Completos**: Integração de cadastro, matrícula, lançamento de notas e geração de relatórios.
- **Sistema de Autenticação**: Implementação de login (simulado) para diferentes perfis de usuário.
- **Validações**: Tratamento de exceções e validação de dados de entrada.

## Como Executar

Para rodar o projeto em sua máquina:

1. Certifique-se de ter o **Java JDK** instalado (versão 11 ou superior recomendada).
2. Compile os arquivos do projeto.
3. Execute a classe principal:
   ```bash
   java src/Main.java
   ```
4. Siga as instruções no menu interativo do terminal.

---
*Projeto desenvolvido por Jeferson Espindola para fins acadêmicos.*
