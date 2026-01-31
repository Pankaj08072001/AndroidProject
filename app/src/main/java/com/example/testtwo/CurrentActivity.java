package com.example.testtwo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

public class CurrentActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private Button btn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_current);

        intitView();
        setUpToolbar();
        btnClick();

    }

    private void intitView() {
        toolbar = findViewById(R.id.toolbar3);
        btn = findViewById(R.id.button2);
    }
    private void setUpToolbar() {
        intitView();
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Current Activity");
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        if (toolbar != null) {
            toolbar.getNavigationIcon().setTint(ContextCompat.getColor(this, R.color.white));
            toolbar.setTitleTextColor(ContextCompat.getColor(this, R.color.white));
        }
    }

    private void btnClick() {
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(CurrentActivity.this, "Current Button Clicked", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}