package com.bar.toolbar;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class ToolbarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toolbar);

        // Finding the toolbar from the XML layout
        Toolbar toolbar = findViewById(R.id.my_toolbar);

        // Setting the toolbar as the Support Action Bar
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Task 2: Standard Toolbar");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Adds back button
        }
    }
}