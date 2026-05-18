package com.example.numberapp;

import android.content.Context;
import android.content.SharedPreferences;
public class ThemePreferences {

    //Stores shared preferences file name
    public static final String PREFS_NAME = "SketchANumberPrefs";

    //Stores the key used for saving pen color
    public static final String KEY_PEN = "pen_color";

    //Stores the key used for saving selected background color
    public static final String KEY_THEME = "bg_theme";

    //Stores default pen color
    public static final int DEFAULT_PEN_COLOR = 0xFF000000;

    //Stores default app theme
    public static final String DEFAULT_THEME = "default";

    //Stores default theme name
    public static final String THEME_DEFAULT = "default";

    //Stores space theme name
    public static final String THEME_SPACE = "space";

    //Stores party theme name
    public static final String THEME_PARTY = "party";

    //Saves selected pen color into shared preference
    public static void savePenColor(Context ctx, int color){
        prefs(ctx).edit().putInt(KEY_PEN, color).apply();
    }

    //Saves selected theme into shared preference
    public static void saveTheme(Context ctx, String theme){
        prefs(ctx).edit().putString(KEY_THEME, theme).apply();
    }

    //Loads selected pen color from shared preference
    public static int loadPenColor(Context ctx){
        return prefs(ctx).getInt(KEY_PEN, DEFAULT_PEN_COLOR);
    }

    //Loads selected theme from shared preference
    public static String loadTheme(Context ctx){
        return prefs(ctx).getString(KEY_THEME, DEFAULT_THEME);
    }

    //Creates and returns the shared preference object
    public static SharedPreferences prefs(Context ctx){
        return ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }
}
