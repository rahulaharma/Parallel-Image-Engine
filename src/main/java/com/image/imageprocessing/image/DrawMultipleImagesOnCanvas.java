package com.image.imageprocessing.image;

import javafx.animation.AnimationTimer;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

public class DrawMultipleImagesOnCanvas {

    private static DrawMultipleImagesOnCanvas instance;
    private Queue<ImageData> queue = new LinkedBlockingQueue<>();
    private GraphicsContext gc;
    private boolean isDrawing = false;

    public static DrawMultipleImagesOnCanvas getInstance(){
        if(instance == null){
            instance= new DrawMultipleImagesOnCanvas();
        }
        return instance;
    }

    public void addImageToQueue(ImageData image){
        queue.offer(image);
    }

    public void initialize(Stage primaryStage){
        Canvas canvas = new Canvas(1280, 720);
        this.gc = canvas.getGraphicsContext2D();
        this.gc.clearRect(0,0, 1280, 720);


        new AnimationTimer() {
            @Override
            public void handle(long now) {
                for (int k = 0; k < 20; k++) {
                    if (!queue.isEmpty()) {
                        ImageData imageData = queue.poll();
                        if (imageData != null) {
                            gc.drawImage(SwingFXUtils.toFXImage(imageData.getImage(), null),
                                    imageData.getI(), imageData.getJ(), imageData.getX(), imageData.getY());
                        }
                    }
                }
            }
        }.start();

        StackPane stack = new StackPane(canvas);
        Scene scene = new Scene(stack, 1280, 720);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Canvas Example");
        primaryStage.show();
    }


}
