/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library;

import java.util.ArrayList;

/**
 * @author Javier Tejera - 2 DAM
 */
public class Library {
    
    ArrayList<Book> books = new ArrayList<>();
   
    /**
     * Crea los libros con los que se trabajarán
     */
    public void createBooks(){
    books.add(new Book("1", "Don Quijote de la Mancha", "Miguel de Cervantes", 15.51));
    books.add(new Book("2", "Orgullo y prejuicio", "Jane Austen", 10.75));
    books.add(new Book("3", "Matar a un ruiseñor", "Harper Lee", 9.89));
    books.add(new Book("4", "1984", "George Orwell", 11.25));
    books.add(new Book("5", "El amor en los tiempos del cólera", "Gabriel García Márquez", 13.49));
    books.add(new Book("978-84-10207-58-5", "Cien años de soledad", "Gabriel García Márquez", 14.99));
    books.add(new Book("9788420471839", "La sombra del viento", "Carlos Ruiz Zafón", 12.31));
    books.add(new Book("9788491050292", "El principito", "Antoine de Saint-Exupéry", 8.99));
    books.add(new Book("9780307474278", "Los juegos del hambre", "Suzanne Collins", 10.25));
    books.add(new Book("9780140449136", "La Odisea", "Homero", 12.99));
    }
    
    //Método para obtener el objeto libro que coincida con el isbn que se pide (primaryController)
    public Book getLibro(String isbn){
        
        for(Book l : books)
            if(l.getIsbn().equals(isbn)){
                return l;
            }
        return null;
    }
    
    //Normalizar el tipo de datos sin guiones
    public static String normalize(String isbn){
        if(isbn.contains("-")){
            isbn = isbn.replaceAll("-", "");
        }
        return isbn;
    }
}
