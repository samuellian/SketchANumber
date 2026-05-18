package com.example.numberapp;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;


import com.nex3z.fingerpaintview.FingerPaintView;

import java.io.IOException;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    //Drawing area where user will draw the number
    public FingerPaintView fpv;

    //Displays target number that user needs to draw
    public TextView tvTargetNumber;

    //Displays feedback after drawing is checked
    public TextView tvFeedback;

    //Button used to clear drawing area
    public Button btnClear;

    //Button used to check drawing
    public Button btnCheck;

    //Stores randomly selected target number
    public int targetNumber;

    //Handles AI number classification
    public MNISTClassifier classifier;

    //Button used to return to start screen
    public Button backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Connects all the stuff from layout file
        fpv = findViewById(R.id.fpv);
        tvTargetNumber = findViewById(R.id.tvTargetNumber);
        tvFeedback = findViewById(R.id.tvFeedback);
        btnClear = findViewById(R.id.btnClear);
        btnCheck = findViewById(R.id.btnCheck);
        backBtn = findViewById(R.id.backBtn);

        //Loads saved pen color from options/preferences
        int penColor = ThemePreferences.loadPenColor(this);

        //Creates the paint object used for drawing
        Paint pen = new Paint();
        pen.setStyle(Paint.Style.STROKE);
        pen.setStrokeWidth(50);
        pen.setColor(penColor);

        //Applies selected pen to drawing area
        fpv.setPen(pen);

        //Applies saved theme to mainActivity
        applyTheme(ThemePreferences.loadTheme(this));

        //Loads AI model used for number recognition
        try {
            classifier = new MNISTClassifier(this);
        } catch (IOException e) {
            Toast.makeText(this, "Error loading model: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }

        //Clears drawing area and feedback text when pressed
        btnClear.setOnClickListener(v -> {
            fpv.clear();
            tvFeedback.setText("");
        });

        //Checks user's drawing when pressed
        btnCheck.setOnClickListener(v -> checkDrawing());

        //Returns user back to start screen
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, StartScreen.class);
                startActivity(intent);
                finish();
            }
        });

        //Chooses the target number
        pickNewNumber();
    }

    //Applies the theme that the user selects to the background, buttons, as well as texts within the MainActivity screen
    public void applyTheme(String theme){
        ConstraintLayout root = findViewById(R.id.mainRoot);

        //Stores colors for bg, clearn button, check button, and back button
        int bgColor;
        int clearTint;
        int checkTint;
        int backTint;

        //Used to change the color of all the text views for the screen
        TextView tvPrompt = findViewById(R.id.tvPrompt);
        TextView tvTargetNumber = findViewById(R.id.tvTargetNumber);
        TextView tvFeedback = findViewById(R.id.tvFeedback);

        //Changes the colors of the background,text, and buttons depending on what theme is selected
        switch (theme) {
            case ThemePreferences.THEME_SPACE:
                bgColor   = 0xFF0D0D2B;
                clearTint = 0xFF3949AB;
                checkTint = 0xFF1565C0;
                backTint  = 0xFF283593;
                tvPrompt.setTextColor(0xFF64B5F6);
                tvTargetNumber.setTextColor(0xFF90CAF9);
                tvFeedback.setTextColor(0xFF64B5F6);
                break;
            case ThemePreferences.THEME_PARTY:
                bgColor   = 0xFFFCE4EC;
                clearTint = 0xFFE91E63;
                checkTint = 0xFFAD1457;
                backTint  = 0xFFC2185B;
                tvPrompt.setTextColor(0xFFE91E63);
                tvTargetNumber.setTextColor(0xFFAD1457);
                tvFeedback.setTextColor(0xFFE91E63);
                break;
            default:
                bgColor   = 0xFFE0F7FA;
                clearTint = 0xFF5E86D7;
                checkTint = 0xFF26A69A;
                backTint  = 0xFFE57373;
                tvPrompt.setTextColor(0xFF26A69A);
                tvTargetNumber.setTextColor(0xFF26A69A);
                tvFeedback.setTextColor(0xFF26A69A);
                break;
        }

        //Applies the selected theme to the background and buttons
        root.setBackgroundColor(bgColor);
        btnClear.setBackgroundTintList(ColorStateList.valueOf(clearTint));
        btnCheck.setBackgroundTintList(ColorStateList.valueOf(checkTint));
        backBtn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(backTint));

    }

    //Chooses new random number for user to draw
    private void pickNewNumber() {
        targetNumber = new Random().nextInt(10);
        tvTargetNumber.setText(String.valueOf(targetNumber));
        tvFeedback.setText("");
        fpv.clear();
    }

    //Checks drawing and compares it with target number
    private void checkDrawing() {

        //Shows error message if AI model failed to load
        if (classifier == null) {
            Toast.makeText(this, "Model not loaded!", Toast.LENGTH_SHORT).show();
            return;
        }

        //Exports user's drawing as bitmap image
        Bitmap drawing = fpv.exportToBitmap();

        //Shows error message if user didn't draw anything
        if (drawing == null) {
            Toast.makeText(this, "Please draw something first!", Toast.LENGTH_SHORT).show();
            return;
        }

        //Uses AI model to predict drawn number
        int predicted = classifier.classify(drawing);

        //Checks if prediction matches target number
        if (predicted == targetNumber) {

            //Displays feedback for if comparison was successful
            tvFeedback.setText("Great job! You got it right!");

            //Loads new number after 2 seconds
            fpv.postDelayed(() -> pickNewNumber(), 2000);
        } else {

            //Displays incorrect feedback
            tvFeedback.setText("So close! Try again!");
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        //Closes AI model when activity is destroyed
        if (classifier != null) {
            classifier.close();
        }
    }
}