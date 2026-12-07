package com.andrusoft.planning.product.app;

import com.andrusoft.planning.product.app.controller.InventoryController;
import com.andrusoft.planning.product.app.controller.LoteController;
import com.andrusoft.planning.product.app.view.ApplicationMenu;
import com.andrusoft.planning.product.app.view.InventoryWindow;
import com.andrusoft.planning.product.app.view.LoteWindow;
import com.andrusoft.planning.product.app.view.ProductoWindow;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {
    
    private static final Logger logger = Logger.getLogger(App.class.getName());
    
    private ProductoWindow productoView;
    private LoteWindow loteView;
    private InventoryWindow inventoryView;
    private InventoryController inventoryController;
    private ApplicationMenu menuBar;

    @Override
    public void start(Stage stage) {
        var javaVersion = SystemInfo.javaVersion();
        var javafxVersion = SystemInfo.javafxVersion();
        
        inventoryController=new InventoryController();
        
        DatabaseConnection database= null;        
        
        try {
            database = new DatabaseConnection();
            if(database.schemaExists()) {
                logger.log(Level.INFO, "Esquema existe");
            } else {                
                logger.log(Level.INFO, "Esquema NO existe");
                database.createSchema();
            }
            
            MyBatisConnection.init();    
            
        } catch (Exception ex) {
            logger.log(Level.SEVERE, ex.getMessage());
        }

        var label = new Label("Hello, JavaFX " + javafxVersion + ", running on Java " + javaVersion + ".");
        label.setId("Principal");
        
        //Se crean las vistas(paginas)
        productoView = new ProductoWindow();
        loteView = new LoteWindow();
        inventoryView = new InventoryWindow();
        
        createTables();
        
        StackPane paginaApp = new StackPane(label, productoView, loteView, inventoryView);
        paginaApp.setId("contenido");
        
        //Se crea menu de la aplicacion
        menuBar = new ApplicationMenu(paginaApp);
        VBox menuBox = new VBox(menuBar);
        menuBox.setId("MenuBar");
        VBox principal = new VBox(menuBox, paginaApp);
        
        var scene = new Scene(principal);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        
        stage.setScene(scene);
        stage.show();
    }
    
    public static void main(String[] args) {
        launch();
    }

    private void createTables() {
        inventoryController.createTable();
        //inventoryController.createPrimaryKey();
        logger.log(Level.INFO, "Tabla de inventarios creada");
    }

}