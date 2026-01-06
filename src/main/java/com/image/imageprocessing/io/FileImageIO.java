package com.image.imageprocessing.io;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class FileImageIO implements ImageReadInf {

    @Override
    public <T> BufferedImage readImage(T src){
        try{
            String path = (String) src;
            File imageFile = new File(path);
            return ImageIO.read(imageFile);
        }catch (Exception ex){
            System.err.println("Not able to read the image");
            return null;
        }
    }

    @Override
    public void sendImage(BufferedImage src){
        if (src == null) {
            System.err.println("Image not provided");
            return;
        }
        try {
            File outputFile = new File("processed_output.jpg");

            boolean result = ImageIO.write(src, "jpg", outputFile);

            if (result) {
                System.out.println("Image saved successfully " + outputFile.getAbsolutePath());
            } else {
                System.err.println("Image format is not supporting");
            }
        } catch (IOException e) {
            System.err.println("Error in saving image " + e.getMessage());
        }
    }

}
