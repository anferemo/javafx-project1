/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.andrusoft.planning.product.app.view;

import com.andrusoft.planning.product.app.SystemInfo;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

/**
 *
 * @author andrusoft
 */
public class WelcomeWindow extends StackPane{
    private static final String JAVA_VERSION = SystemInfo.javaVersion();
    private static final String JAVA_FX_VERSION = SystemInfo.javafxVersion();
    private final Label label = new Label("Hello, JavaFX " + JAVA_FX_VERSION + ", running on Java " + JAVA_VERSION + ".");;
    
    public WelcomeWindow() {
        super();
        super.setId("Principal");
        super.getChildren().add(this.label);
    }
    
}
