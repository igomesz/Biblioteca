package program;

import entities.Book;
import entities.LibraryService;
import entities.Loan;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("--- CADASTRO DE LIVRO ---");
            System.out.print("Digite o titulo do livro: ");
            String nameBook = sc.nextLine();
            System.out.print("Digite o autor do livro: ");
            String nameAuthor = sc.nextLine();
            System.out.print("Digite o numero de paginas: ");
            int numberPages = sc.nextInt();

            Book book = new Book(nameBook, nameAuthor, numberPages);

            System.out.println();
            System.out.println("--- CADASTRO DE EMPRESTIMO ---");
            sc.nextLine();
            System.out.print("Digite o nome de quem vai pegar o livro: ");
            String nameLoan = sc.nextLine();
            System.out.print("Digite a data de emprestimo (DD/MM/YYYY): ");
            LocalDate dateStart = LocalDate.parse(sc.next(), fmt);
            System.out.print("Digite a data de devolucao (DD/MM/YYYY): ");
            LocalDate dateFinish = LocalDate.parse(sc.next(), fmt);

            Loan loan = new Loan(nameLoan, dateStart, dateFinish, book);

            LibraryService libraryService = new LibraryService(loan);
            libraryService.registerLoan();

            System.out.println();
            System.out.println("[PROCESSANDO REQUISIÇÃO...]");
            System.out.println();

            System.out.println(">> Sucesso: Emprestimo registrado com exito!");
            System.out.println(">> Detalhes: " + loan.toString());

        }
        catch (RuntimeException e){
            System.out.println();
            System.out.println(e.getMessage());
            System.out.println("O programa foi encerrado devido a dados invalidos.");
        }

        sc.close();

    }
}