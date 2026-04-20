package com.jeremy;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;


public class Movies {
    public GridPane getView(){
        
        Text text3= new Text("Genres : ");
        Text text4= new Text ("Names : ");
        Text text5= new Text("Registered : ");

        TextField textField2 = new TextField();
        ComboBox<String> comboBox2= new ComboBox<>();
        ComboBox<String> comboBox3= new ComboBox<>();
        
        Button button3= new Button("Save");
        Button button4= new Button("Remove");

        GridPane gridPane2 = new GridPane();

        gridPane2.setMinSize(600, 400);
        gridPane2.setPadding(new Insets(10,10,10,10));
        gridPane2.setVgap(10);
        gridPane2.setHgap(10);
        gridPane2.setAlignment(Pos.CENTER);

        gridPane2.add(text3, 0,0);
        gridPane2.add(comboBox2,1,0);

        gridPane2.add(text4, 0,1);
        gridPane2.add(textField2,1,1);
        gridPane2.add(button3,1,2);

        gridPane2.add(text5, 0,3);
        gridPane2.add(comboBox3,1,3);
        gridPane2.add(button4,1,4);

        button3.setStyle("-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size:13pt;");
        button4.setStyle("-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size:13pt;");
        
        text3.setStyle("-fx-font: normal bold 20px 'serif' ");
        text4.setStyle("-fx-font: normal bold 20px 'serif' ");
        text5.setStyle("-fx-font: normal bold 20px 'serif' ");

        gridPane2.setStyle("-fx-background-color: BEIGE;");
        
        return gridPane2;
    }
}
