    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.andrusoft.planning.product.app.view;

import com.andrusoft.planning.product.app.model.Inventory;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableRow;

/**
 *
 * @author andrusoft
 */
public class InventoryTableCell extends TableCell<Inventory, String>{
    
    @Override
    protected void updateItem(String item, boolean empty) {
        TableRow<Inventory> actualRow = getTableRow();
        if(!empty && actualRow!=null) {
            Double value = Double.valueOf(item);            
            super.updateItem(item,  empty);
            setText(item);
            double signum = Math.signum(value);
            if (signum <=0 ) {
                actualRow.setStyle("-fx-background-color: #ffcccc");
                setStyle("-fx-text-fill: #4169E1");
            } else{
                actualRow.setStyle("-fx-background-color: #ffffff");
                setStyle("-fx-text-fill: #32CD32");
            }
        }                   
    }
}
