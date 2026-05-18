package com.example.numberapp;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class ImageProcessor {

    //Stores the standard image size
    private static final int IMG_SIZE = 28;

    //Converts drawing bitmap to ByteBuffer that MNIST model uses
    public static ByteBuffer bitmapToByteBuffer(Bitmap bitmap) {
        //Resizes drawing to 28x28 pixels for MNIST model
        Bitmap scaled = Bitmap.createScaledBitmap(bitmap, IMG_SIZE, IMG_SIZE, true);

        //Creates buffer to store pixel values for AI model
        ByteBuffer buffer = ByteBuffer.allocateDirect(IMG_SIZE * IMG_SIZE * 4);
        buffer.order(ByteOrder.nativeOrder());
        buffer.rewind();

        //Stores all of the pixels from the scaled image
        int[] pixels = new int[IMG_SIZE * IMG_SIZE];
        scaled.getPixels(pixels, 0, IMG_SIZE, 0, 0, IMG_SIZE, IMG_SIZE);

        //Loops through every pixel and converts it to float value
        for (int pixel : pixels) {

            //White background pixels are stored as 0
            if (pixel == -1) {
                buffer.putFloat(0.0f);

            //Drawn pixels are stored as 1
            } else {
                buffer.putFloat(1.0f);
            }
        }

        //Moves buffer position back to beginning before returning it
        buffer.rewind();
        return buffer;
    }
}