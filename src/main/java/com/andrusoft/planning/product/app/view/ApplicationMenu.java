/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.andrusoft.planning.product.app.view;

import javafx.event.ActionEvent;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.Pane;

/**
 * Clase encargada de La logica del menu de la aplicacion
 * @author andrusoft
 */
public class ApplicationMenu extends MenuBar{
    
    protected Pane contenido;
    
    private Menu menuProducto;
    private Menu menuLote;
    private Menu menuInventario;

    public ApplicationMenu(Pane contenido) {
        super();
        this.contenido = contenido;
        createMenu();
    }
    
    private void createMenu() {
        createMenuProducto();
        createMenuLote();
        createMenuInventario();
    }
    
    private void createMenuProducto() {
        menuProducto = new Menu("Producto");
        MenuItem itemVerProducto = new MenuItem("Ver");
        menuProducto.getItems().add(itemVerProducto);
        MenuItem itemVolver = new MenuItem("Volver"); 
        menuProducto.getItems().add(itemVolver);
        
        itemVerProducto.setOnAction((ActionEvent action) -> {            
            contenido.getChildren().forEach((var page) -> {
                if(!page.getId().equals("ProductWindow") && !page.getId().equals("MenuBar")) {
                    page.setVisible(false);
                } else {
                    page.setVisible(true);
                }
            });            
        });
        
        itemVolver.setOnAction((ActionEvent action) -> {
            contenido.getChildren().forEach((var page) -> {
                if(!page.getId().equals("Principal") && !page.getId().equals("MenuBar")) {
                    page.setVisible(false);
                } else {
                    page.setVisible(true);
                }
            });            
        });
    }
    
    private void createMenuLote() {
        menuLote = new Menu("Lotes");
        MenuItem item2 = new MenuItem("Ver"); 
        menuLote.getItems().add(item2);        
        super.getMenus().addAll(menuProducto, menuLote);
        
        item2.setOnAction((ActionEvent action) -> {
            contenido.getChildren().forEach((var page) -> {
                if(!page.getId().equals("LoteWindow") && !page.getId().equals("MenuBar")) {
                    page.setVisible(false);
                } else {
                    page.setVisible(true);
                }
            });
        });
    }
    
    private void createMenuInventario() {
        menuInventario = new Menu("Inventario");
        MenuItem itemLoadFile = new MenuItem("Ver Inventario");
        menuInventario.getItems().add(itemLoadFile);
        super.getMenus().add(menuInventario);
        
        
        itemLoadFile.setOnAction((ActionEvent action)-> {
            contenido.getChildren().forEach((var page) -> {
                if(!page.getId().equals("InventoryWindow") && !page.getId().equals("MenuBar")) {
                    page.setVisible(false);
                } else {
                    page.setVisible(true);
                }
            });
        });
    }
}
