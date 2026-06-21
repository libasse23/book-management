package sn.iage.isi.main;

import sn.iage.isi.entities.Book;
import sn.iage.isi.entities.Category;
import sn.iage.isi.repositories.BookRepository;
import sn.iage.isi.repositories.CategoryRepository;

public class Main {
    public static void main(String[] args) {
        CategoryRepository categoryRepository = new CategoryRepository();
        BookRepository bookRepository = new BookRepository();


        Category roman = categoryRepository.create(
                Category.builder().name("Roman").build()
        );
        System.out.println("Catégorie créée : " + roman);


        Book book = Book.builder()
                .title("Les Misérables")
                .author("Victor Hugo")
                .publicationYear(1862)
                .countPages(1463)
                .category(roman)
                .build();

        Book savedBook = bookRepository.createBook(book);
        System.out.println("Livre créé : " + savedBook);


        System.out.println("\n--- Tous les livres ---");
        for (Book b : bookRepository.ListAllBooks()) {
            System.out.println(b);
        }


        System.out.println("\nNombre total de livres : " + bookRepository.countAllBooks());
    }
}