package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Loan {

    private String nameLoan;
    private LocalDate dateStart;
    private LocalDate dateFinish;

    private Book book;
    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Loan(String nameLoan, LocalDate dateStart, LocalDate dateFinish, Book book) {
        this.nameLoan = nameLoan;
        this.dateStart = dateStart;
        this.dateFinish = dateFinish;
        this.book = book;
    }

    public String getNameLoan() {
        return nameLoan;
    }

    public LocalDate getDateStart() {
        return dateStart;
    }

    public LocalDate getDateFinish() {
        return dateFinish;
    }

    public Book getBook() {
        return book;
    }

    @Override
    public String toString(){
        String dataFormatada = dateFinish.format(fmt);

        return String.format("O livro '%s' foi emprestado para %s ate %s",
        book.getNameBook(),
        getNameLoan(),
        dataFormatada);
    }

}
