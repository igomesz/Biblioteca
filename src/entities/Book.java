package entities;

public class Book {

    private String nameBook;
    private String nameAuthor;
    private int numberPages;

    public Book(String nameBook, String nameAuthor, int numberPages) {
        if (numberPages <= 0){
            throw new RuntimeException("[ERRO DO SISTEMA] Falha ao criar o livro: O número de páginas deve ser maior que zero!");
        }
        this.nameBook = nameBook;
        this.nameAuthor = nameAuthor;
        this.numberPages = numberPages;
    }

    public String getNameBook() {
        return nameBook;
    }

    public String getNameAuthor() {
        return nameAuthor;
    }

    public int getNumberPages() {
        return numberPages;
    }

}
