package com.bar.toolbar; // Change this to your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Implementation of Default Action Bar
        // No extra code needed for setup if theme is Theme.MaterialComponents.DayNight.DarkActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Task 1: Default Action Bar");
            getSupportActionBar().setSubtitle("Main Activity");
        }

        // Navigation to Task 2: Standard Toolbar
        Button btnToolbar = findViewById(R.id.btnToolbar);
        btnToolbar.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ToolbarActivity.class));
        });

        // Navigation to Task 3: Custom Toolbar
        Button btnCustom = findViewById(R.id.btnCustom);
        btnCustom.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, CustomToolbarActivity.class));
        });
    }

    // Adding Menu Items to the Action Bar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate your menu here (create res/menu/main_menu.xml first)
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            Toast.makeText(this, "Settings Clicked", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}