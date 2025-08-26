package ru.oneme.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.Looper;
import android.os.Handler;

import java.util.Random;

public class MainActivity extends Activity {
    Random random = new Random();
    int delay = 1000 + random.nextInt(3000);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            throw new RuntimeException("Unsupported device!");
        }, delay);
    }
}