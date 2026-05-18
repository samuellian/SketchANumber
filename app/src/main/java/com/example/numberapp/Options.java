package com.example.numberapp;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class Options extends AppCompatActivity{

    //Used to keep track of the current pen color
    public int selectedPenColor;

    //Used to keep track of the current theme
    public String selectedTheme;

    //Used to display the current theme selected
    public TextView tvCurrentTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.options);


        //Loads the saved pen color and theme
        selectedPenColor = ThemePreferences.loadPenColor(this);
        selectedTheme = ThemePreferences.loadTheme(this);

        //Connects current theme to the label
        tvCurrentTheme = findViewById(R.id.tvCurrentTheme);

        //Grouping for the pen color
        RadioGroup rgPenColor = findViewById(R.id.rgPenColor);

        //Checks to see which button is pressed and then sets the pen color based on what is pressed
        if(selectedPenColor == 0xFFE53935) {
            rgPenColor.check(R.id.rbRed);
        } else if (selectedPenColor == 0xFF1E88E5) {
            rgPenColor.check(R.id.rbBlue);
        } else if (selectedPenColor == 0xFF43A047) {
            rgPenColor.check(R.id.rbGreen);
        } else if (selectedPenColor == 0xFF8E24AA) {
            rgPenColor.check(R.id.rbPurple);
        } else {
            rgPenColor.check(R.id.rbBlack);
        }

        //Changes the selected pen color whenever the user clicks a different option
        rgPenColor.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbRed) {
                selectedPenColor = 0xFFE53935;
            } else if (checkedId == R.id.rbBlue) {
                selectedPenColor = 0xFF1E88E5;
            } else if (checkedId == R.id.rbGreen) {
                selectedPenColor = 0xFF43A047;
            } else if (checkedId == R.id.rbPurple) {
                selectedPenColor = 0xFF8E24AA;
            } else {
                selectedPenColor = 0xFF000000; // Black
            }

        });

        //Sets the theme according to what the user presses, default for default, space for space, party for party
        findViewById(R.id.btnThemeDefault).setOnClickListener(v -> selectTheme(ThemePreferences.THEME_DEFAULT));
        findViewById(R.id.btnThemeSpace).setOnClickListener(v -> selectTheme(ThemePreferences.THEME_SPACE));
        findViewById(R.id.btnThemeParty).setOnClickListener(v -> selectTheme(ThemePreferences.THEME_PARTY));

        //Saves the selected theme and closes the option screen
        findViewById(R.id.btnSaveOptions).setOnClickListener(v -> {
            ThemePreferences.savePenColor(this, selectedPenColor);
            ThemePreferences.saveTheme(this, selectedTheme);

            finish();
        });

        //Applies the theme and refreshes the text that tells the user what theme is selected
        refreshThemeLabel();
        applyThemeToOptions(selectedTheme);
    }

    //This is what changes the theme of the app itself
    public void selectTheme(String theme){
        selectedTheme = theme;
        refreshThemeLabel();
        applyThemeToOptions(selectedTheme);
    }

    //Refreshes the text that tells the user what theme is selected each time the user clicks on a different one
    public void refreshThemeLabel(){
        switch (selectedTheme){
            case ThemePreferences.THEME_SPACE:
                tvCurrentTheme.setText("Selected: Space");
                break;
            case ThemePreferences.THEME_PARTY:
                tvCurrentTheme.setText("Selected: Party");
                break;
            default:
                tvCurrentTheme.setText("Selected: Default");
        }
    }

    //Applies the theme that the user selected to the background, buttons, and text
    public void applyThemeToOptions(String theme){
        View root = findViewById(R.id.optionsRoot);

        //Stores background color
        int bgColor;

        //Used to change the color of all the text views for the screen
        TextView tvTitle = findViewById(R.id.tvOptionsTitle);
        TextView tvPenLabel = findViewById(R.id.tvPenLabel);
        TextView tvTheme = findViewById(R.id.tvThemeLabel);
        TextView currentTheme = findViewById(R.id.tvCurrentTheme);

        //Changes the colors of the background and text depending on what theme is selected
        switch(theme){
            case ThemePreferences.THEME_SPACE:
                bgColor = 0xFF0D0D2B;
                tvTitle.setTextColor(0xFF90CAF9);
                tvPenLabel.setTextColor(0xFF64B5F6);
                tvTheme.setTextColor(0xFF64B5F6);
                currentTheme.setTextColor(0xFFE0F7FA);
                break;
            case ThemePreferences.THEME_PARTY:
                bgColor = 0xFFFCE4EC;
                tvTitle.setTextColor(0xFFAD1457);
                tvPenLabel.setTextColor(0xFFE91E63);
                tvTheme.setTextColor(0xFFE91E63);
                currentTheme.setTextColor(0xFF0D0D2B);
                break;
            default:
                bgColor = 0xFFE0F7FA;
                tvTitle.setTextColor(0xFF0277BD);
                tvPenLabel.setTextColor(0xFF26A69A);
                tvTheme.setTextColor(0xFF26A69A);
                currentTheme.setTextColor(0xFF0D0D2B);
                break;
        }

        //Applies the selected background color to the options screen.
        root.setBackgroundColor(bgColor);
    }
}
