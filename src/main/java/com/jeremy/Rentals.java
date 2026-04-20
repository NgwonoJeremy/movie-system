package com.jeremy;

import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;

public class Rentals {
    public GridPane getView() {

        Text text9 = new Text("Customer : ");
        Text text10 = new Text ("Genre : ");
        Text text11= new Text ("Movies :");
        Text text12= new Text("Borrowed: ");
        Text text13= new Text("Returned: ");

        ComboBox<String> comboBox5 = new ComboBox<>();
        ComboBox<String> comboBox6 = new ComboBox<>();
        ComboBox<String> comboBox7 = new ComboBox<>();
        ComboBox<String> comboBox8 = new ComboBox<>();
        ComboBox<String> comboBox9 = new ComboBox<>();

        Button button5 = new Button("Save Rental");
        Button button6 = new Button("Remove Rental");

        GridPane gridPane4 = new GridPane();

        gridPane4.setMinSize(600, 400);
        gridPane4.setPadding(new Insets(10,10,10,10));
        gridPane4.setVgap(10);
        gridPane4.setHgap(10);
        gridPane4.setAlignment(Pos.CENTER);

        gridPane4.add(text9, 0,0);
        gridPane4.add(comboBox5,1,0);
        

        gridPane4.add(text10, 0, 1);
        gridPane4.add(comboBox6, 1,1);
    
        gridPane4.add(text11, 0, 2);
        gridPane4.add(comboBox7,1,2);
        gridPane4.add(button5,1,3);

        gridPane4.add(text12, 0, 4);
        gridPane4.add(comboBox8,1,4);
        gridPane4.add(button6,1,5);

        gridPane4.add(text13, 0, 6);
        gridPane4.add(comboBox9, 1,6);



        button5.setStyle("-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size:13pt;");
        button6.setStyle("-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size:13pt;");
        
        text9.setStyle("-fx-font: normal bold 20px 'serif' ");
        text10.setStyle("-fx-font: normal bold 20px 'serif' ");
        text11.setStyle("-fx-font: normal bold 20px 'serif' ");
        text12.setStyle("-fx-font: normal bold 20px 'serif' ");
        text13.setStyle("-fx-font: normal bold 20px 'serif' ");

        gridPane4.setStyle("-fx-background-color: BEIGE;");

        return gridPane4;
   }  
}
