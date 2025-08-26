package com.yoselinsystems.lineas.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.shape.Line;

public class LineasController {
    @FXML
    private Button btnDibujar;

    @FXML
    void onDraw(ActionEvent event) {
        Line line = new Line();
        line.setStartX(200.0);
        line.setStartY(50.0);
        line.setEndX(400.0);
        line.setEndY(150.0);
        Group root = new Group(line);
        btnDibujar.getScene().setRoot(root);
        Canvas miCanvas = new Canvas(600, 400);
        GraphicsContext gc = miCanvas.getGraphicsContext2D();
        gc.strokeLine(10, 10, 100, 100); // Dibuja una línea desde (10,10) hasta (100,100)
        root.getChildren().add(miCanvas);

    }

}

