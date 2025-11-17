package com.desarrollodeinterfaces.libreria;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import library.Library;

/**
 * @author Javier Tejera - 2 DAM
 */
public class App extends Application {

    private static Scene scene;
    
    /**
    * Inicia la aplicación JavaFX.
    * Crea los libros, carga la interfaz principal (primary.fxml) 
    * y muestra la ventana principal.
    * @param stage ventana principal de la aplicación
    * @throws IOException si ocurre un error al cargar el archivo FXML
    */
    @Override
    public void start(Stage stage) throws IOException {
        
        Library l = new Library();
        l.createBooks();
        
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("primary.fxml"));
        Parent root = fxmlLoader.load();
        
        PrimaryController controller = fxmlLoader.getController();
        controller.setBiblio(l);
        
        scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Librería - Javier Tejera");
        stage.show();
    }

    /**
     * Con esto, indicamos si el fxml es primary o secondary
     * @param fxml
     * @throws IOException 
     */
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    /**
     * Main que inicia la ventana
     * @param args 
     */
    public static void main(String[] args) {
        launch();
    }

}