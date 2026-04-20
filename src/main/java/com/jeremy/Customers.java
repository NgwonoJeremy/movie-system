package com.jeremy;

import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;

public class Customers {
    public GridPane getView() {

    Text text5 = new Text("Name : ");
    Text text6 = new Text ("Phone : ");
    Text text7= new Text ("Email :");
    Text text8= new Text("Registered");
    TextField textField3 = new TextField();
    TextField textField4 = new TextField();
    TextField textField5 = new TextField();

    ComboBox<String> comboBox4 = new ComboBox<>();

    Button button5 = new Button("Save");
    Button button6 = new Button("Remove");

    GridPane gridPane3 = new GridPane();

    gridPane3.setMinSize(600, 400);
    gridPane3.setPadding(new Insets(10,10,10,10));
    gridPane3.setVgap(10);
    gridPane3.setHgap(10);
    gridPane3.setAlignment(Pos.CENTER);

    gridPane3.add(text5, 0,0);
    gridPane3.add(textField3,1,0);
    

    gridPane3.add(text6, 0, 1);
    gridPane3.add(textField4, 1,1);
   
    gridPane3.add(text7, 0, 2);
    gridPane3.add(textField5,1,2);
    gridPane3.add(button5,1,3);

    gridPane3.add(text8, 0, 4);
    gridPane3.add(comboBox4,1,4);
    gridPane3.add(button6,1,5);



    button5.setStyle("-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size:13pt;");
    button6.setStyle("-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size:13pt;");
    
    text5.setStyle("-fx-font: normal bold 20px 'serif' ");
    text6.setStyle("-fx-font: normal bold 20px 'serif' ");
    text7.setStyle("-fx-font: normal bold 20px 'serif' ");
    text8.setStyle("-fx-font: normal bold 20px 'serif' ");
    gridPane3.setStyle("-fx-background-color: BEIGE;");

    return gridPane3;
   }  
}
