# Sistema de Empréstimo de Livros 📚

Este é um projeto console desenvolvido em **Java** focado no gerenciamento, validação e registro de empréstimos de livros em uma biblioteca virtual. O sistema valida dados cadastrais, manipula datas no formato brasileiro e garante que regras de negócio cruciais sejam respeitadas antes de consolidar qualquer operação.

O objetivo principal foi aplicar os conceitos de **Composição de Objetos**, **Injeção de Dependência implícita via Serviço** e **Tratamento Avançado de Exceções (`Exception Handling`)**.

---

## 🛠️ Tecnologias e Conceitos Utilizados

*   **Linguagem:** Java (JDK 17 ou superior recomendado)
*   **Manipulação de Datas:** API `java.time` (`LocalDate`, `DateTimeFormatter`), abandonando as classes antigas e defasadas (`Date` e `Calendar`).
*   **Padrão de Arquitetura:** Camada de Serviço (`LibraryService`) isolando a lógica de negócio e validação da interface de usuário.

### 🧩 Conceitos de Engenharia de Software Aplicados

*   **Composição de Objetos:** A classe `Loan` (Empréstimo) possui uma associação do tipo "tem um" com a classe `Book` (Livro).
*   **Defensive Programming (Programação Defensiva):** Lançamento manual de exceções com `throw new RuntimeException` direto nos construtores e métodos de serviço para impedir a criação de objetos em estados inválidos.
*   **Polimorfismo / Sobrescrita de Métodos:** Sobrescrita customizada do método `toString()` na classe `Loan` para formatar a saída dos detalhes do empréstimo de forma elegante.

---

## 💻 Estrutura do Projeto

O projeto segue uma divisão limpa entre a interface console e o domínio da aplicação:

```text
src/
│
├── entities/                 # Domínio e Regras de Negócio
│   ├── Book.java             # Entidade que representa o livro e suas restrições
│   ├── Loan.java             # Entidade que compõe Livro + Dados do Empréstimo
│   └── LibraryService.java   # Camada de serviço que valida as regras de negócio
│
└── program/                  # Camada de Interface (User Interface)
    └── Main.java             # Captura de dados com Scanner e tratamento do fluxo (try-catch)