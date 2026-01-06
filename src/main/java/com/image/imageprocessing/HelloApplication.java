package com.image.imageprocessing;

import com.image.imageprocessing.filter.GreyScaleFilter;
import com.image.imageprocessing.filter.ImageFilter;
import com.image.imageprocessing.image.DrawMultipleImagesOnCanvas;
import com.image.imageprocessing.io.FileImageIO;
import com.image.imageprocessing.io.ImageReadInf;
import com.image.imageprocessing.processor.ImageProcessor;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Scanner;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        DrawMultipleImagesOnCanvas drawMultipleImagesOnCanvas = DrawMultipleImagesOnCanvas.getInstance();
        drawMultipleImagesOnCanvas.initialize(stage);

        ImageReadInf imageIO = new FileImageIO();
        BufferedImage image = imageIO.readImage("E:\\imageProcessor\\src\\main\\java\\com\\image\\imageprocessing\\io\\test.jpg");
        if (image == null) {
            System.err.println("Image not found! Check path!");
            return;
        }
        ImageProcessor processor = new ImageProcessor();
        ImageFilter imageFilter = new GreyScaleFilter();
        new Thread(() -> {
            Scanner sc = new Scanner(System.in);
            boolean loop = true;

            while (loop) {
                System.out.println("\n\n----Welcome to Image Processing App----");
                System.out.println("Process image -:");
                System.out.println("1. Asynchronously");
                System.out.println("2. Synchronously");
                System.out.println("3. Exit");
                System.out.print("Enter your choice [1-3]: ");

                int choice = sc.nextInt();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Starting Async Processing...");
                        BufferedImage filteredImage = processor.processImage(image, 40, imageFilter,true);
                        System.out.println("Saving processed image...");
                        imageIO.sendImage(filteredImage);
                    }
                    case 2 -> {
                        System.out.println("Starting Sync Processing...");
                        BufferedImage filteredImage = processor.processImage(image, 40, imageFilter,false);
                        System.out.println("Saving processed image...");
                        imageIO.sendImage(filteredImage);
                    }
                    case 3 -> {
                        loop = false;
                        Platform.exit();
                    }
                    default -> System.out.println("Wrong Input, please make sure to give integer [1-3]");
                }
            }
            System.out.println("\nThank you for using the App.");
            sc.close();
            System.exit(0);
        }).start();

        Platform.setImplicitExit(false);
    }

    public static void main(String[] args) {
        launch();
    }
}