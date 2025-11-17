package com.desarrollodeinterfaces.libreria;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import library.Book;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.io.IOException;
import javafx.stage.Stage;
import library.Library;

/**
 * @author Javier Tejera - 2 DAM
 */
public class PrimaryController {
    private Library l;

    public void setBiblio(Library l) {
        this.l = l;
    }

    @FXML
    private Button searchButton;
    @FXML
    private TextField isbnField;
    @FXML
    private VBox primaryWindow;
    @FXML
    private AnchorPane primaryPane;
    @FXML
    private Label isbnLabel;
    @FXML
    private Label controlLabel;
    
    /**
    * Método llamado al buscar un libro por su ISBN (presionar el botón buscar).
    * Obtiene el ISBN del campo de texto, busca el libro en la biblioteca
    * y muestra una ventana con los resultados o un mensaje de error.
    * 
    * @throws IOException si ocurre un error al cargar el archivo FXML
    */
    @FXML
    private void openSearchBookByISBN() throws IOException {
        
        String isbnToSearch = isbnField.getText();
        isbnToSearch = l.normalize(isbnToSearch); //Método para normalizar el tipo de dato
        
        Book book = l.getLibro(isbnToSearch);

        if (book != null) {
                FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("secondary.fxml"));
                Parent root = fxmlLoader.load();

                SecondaryController controller = fxmlLoader.getController();
                controller.setLibro(book);

                Stage stage = new Stage();
                stage.setTitle("Resultado de la búsqueda");
                stage.setScene(new Scene(root));
                stage.show();

        } else {
            controlLabel.setText("No se ha encontrado el libro con el ISBN: " + isbnToSearch);
        }
    }
}
