package com.desarrollodeinterfaces.libreria;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import library.Book;

/**
 * @author Javier Tejera - 2 DAM
 */
public class SecondaryController {
    private Book book;

    public void setLibro(Book book) {
        this.book = book;
        showBook();
    }
    
    @FXML
    private Button closeButton;
    @FXML
    private Label isbnLabel;
    @FXML
    private Label authorLabel;
    @FXML
    private Label nameLabel;
    @FXML
    private Label priceLabel;
    @FXML
    private TextField isbnField;
    @FXML
    private TextField authorField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField priceField;
    @FXML
    private VBox secondaryWindow;
    @FXML
    private AnchorPane secondaryPane;

    /**
     * Cerrar la ventana cuando se pulsa el botón cerrar
     * @throws IOException 
     */
    @FXML
    private void closeSecondWindow() throws IOException {
        Stage s = (Stage) closeButton.getScene().getWindow();
        s.close();
    }
    
    //Con esto completamos los campos de la ventana
    public void showBook(){
        
        if(book != null) {
            isbnField.setText(book.getIsbn());
            authorField.setText(book.getAuthor());
            nameField.setText(book.getTitle());
            priceField.setText(String.valueOf(book.getPrice() + " €"));
        }
        
    }
}