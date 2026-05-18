package com.example.numberapp;

import android.widget.Button;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StartScreen extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.start_screen);

        //Buttons from layout file
        Button startBtn = findViewById(R.id.startBtn);
        Button optionsBtn = findViewById(R.id.options);

        //Starts the main screen when start button is pressed
        startBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StartScreen.this, MainActivity.class);
                startActivity(intent);
            }
        });

        //Opens the options screen when options button is pressed
        optionsBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick (View v){
                Intent intent = new Intent(StartScreen.this, Options.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume(){
        super.onResume();

        //Reapplies selected theme whenever the screen is reopened
        applyTheme();
    }

    //Applies the theme that the user selected to the background, buttons, and text
    public void applyTheme(){
        //Loads saved theme preference
        String theme = ThemePreferences.loadTheme(this);

        //Connects root layout of the screen
        View root = findViewById(R.id.startRoot);

        //Stores colors for background, start button, and optoins button
        int bgColor;
        int startTint;
        int optionsTint;


        //Changes the colors of the background and buttons depending on what theme is selected
        switch(theme){
            case ThemePreferences.THEME_SPACE:
                bgColor = 0xFF0D0D2B;
                startTint = 0xFF3949AB;
                optionsTint = 0xFF1A237E;
                break;
            case ThemePreferences.THEME_PARTY:
                bgColor = 0xFFFCE4EC;
                startTint = 0xFFE91E63;
                optionsTint = 0xFFAD1457;
                break;
            default:
                bgColor = 0xFFE0F7FA;
                startTint = 0xFF5E86D7;
                optionsTint = 0xFF26A69A;
                break;
        }

        //Applies selected colors to background and buttons
        root.setBackgroundColor(bgColor);
        Button startBtn = findViewById(R.id.startBtn);
        Button optionsBtn = findViewById(R.id.options);

        startBtn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(startTint));
        optionsBtn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(optionsTint));
    }
}
