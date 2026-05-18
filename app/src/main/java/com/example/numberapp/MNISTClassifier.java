package com.example.numberapp;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;

import org.tensorflow.lite.Interpreter;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

public class MNISTClassifier {

    //Runs TensorFlow Lite AI Model
    public Interpreter interpreter;

    //Stores total number of digit classes from 0-9
    public static final int NUM_CLASSES = 10;

    //Loads AI model when classifier is closed
    public MNISTClassifier(Context context) throws IOException {
        MappedByteBuffer model = loadModelFile(context, "mnist.tflite");
        interpreter = new Interpreter(model);
    }

    //Loads the TensorFlow Lite model file from assets folder
    public MappedByteBuffer loadModelFile(Context context, String filename) throws IOException {
        AssetFileDescriptor fileDescriptor = context.getAssets().openFd(filename);
        FileInputStream inputStream = new FileInputStream(fileDescriptor.getFileDescriptor());
        FileChannel fileChannel = inputStream.getChannel();
        long startOffset = fileDescriptor.getStartOffset();
        long declaredLength = fileDescriptor.getDeclaredLength();

        //Maps model file into memory for faster access
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength);
    }

    //Classifies user's drawing and predicts digit
    public int classify(Bitmap bitmap) {

        //Converts bitmap into a format the AI model can understand
        ByteBuffer input = ImageProcessor.bitmapToByteBuffer(bitmap);

        //Stores the prediction scores for each digit
        float[][] output = new float[1][NUM_CLASSES];

        //Runs AI model using drawing input
        interpreter.run(input, output);

        //Stores predicted digit with the highest confidence score
        int predictedDigit = 0;
        float highestScore = output[0][0];

        //Loops through all prediction socres to find highest one
        for (int i = 1; i < NUM_CLASSES; i++) {
            if (output[0][i] > highestScore) {
                highestScore = output[0][i];
                predictedDigit = i;
            }
        }

        //Returns predicted digit
        return predictedDigit;
    }

    //Closes interpreter
    public void close() {
        if (interpreter != null) {
            interpreter.close();
        }
    }
}