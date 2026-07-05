package entities;

public class LibraryService {

    private Loan loan;

    public LibraryService(Loan loan) {
        this.loan = loan;
    }

    public void registerLoan(){
        if (loan.getBook() == null) {
            throw new RuntimeException("[ERROR] O livro nao poder ser nulo!");
        }
        if (loan.getDateStart() == null) {
            throw new RuntimeException("[ERROR] A data de emprestimo nao pode ser nula!");
        }
        if (loan.getDateFinish() == null) {
            throw new RuntimeException("[ERROR] A data de devolucao nao pode ser nula!");
        }
        if (loan.getNameLoan().isEmpty()) {
            throw new RuntimeException("[ERROR] O nome de quem vai pegar emprestado nao pode ser nulo!");
        }
        if (loan.getDateFinish().isBefore(loan.getDateStart())){
            throw new RuntimeException("[ERROR] A data de devolucao deve ser depois da data de emprestimo");
        }

    }

}
