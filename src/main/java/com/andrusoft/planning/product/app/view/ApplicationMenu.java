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
 *
 * @author andrusoft
 */
public class ApplicationMenu extends MenuBar{
    
    protected Pane contenido;
    
    private Menu menu1;
    private Menu menu2;
    private Menu menu3;

    public ApplicationMenu(Pane contenido) {
        super();
        this.contenido = contenido;
        createMenu();
    }
    
    private void createMenu() {
        menu1 = new Menu("Producto");
        MenuItem itemVerProducto = new MenuItem("Ver");
        menu1.getItems().add(itemVerProducto);
        MenuItem itemVolver = new MenuItem("Volver"); 
        menu1.getItems().add(itemVolver);
        
        menu2 = new Menu("Lotes");
        MenuItem item2 = new MenuItem("Ver"); 
        menu2.getItems().add(item2);        
        super.getMenus().addAll(menu1, menu2);
        
        menu3 = new Menu("Inventario");
        MenuItem itemLoadFile = new MenuItem("Ver Inventario");
        menu3.getItems().add(itemLoadFile);
        super.getMenus().add(menu3);
        
        
        itemVerProducto.setOnAction((ActionEvent action) -> {            
            contenido.getChildren().forEach((var page) -> {
                if(!page.getId().equals("ProductWindow") && !page.getId().equals("MenuBar")) {
                    page.setVisible(false);
                } else {
                    page.setVisible(true);
                }
            });            
        });
        
        item2.setOnAction((ActionEvent action) -> {
            contenido.getChildren().forEach((var page) -> {
                if(!page.getId().equals("LoteWindow") && !page.getId().equals("MenuBar")) {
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
