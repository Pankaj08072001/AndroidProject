package com.example.testtwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    Button btn, btn1;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setUpToolbar();
        btnClick();
    }

    private void intitView() {
        btn = findViewById(R.id.btnCategory1);
        btn1 = findViewById(R.id.btnCategory2);
        toolbar = findViewById(R.id.toolbar);
    }

    private void setUpToolbar() {
        intitView();
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Main Activity");
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        if (toolbar != null) {
            toolbar.getNavigationIcon().setTint(ContextCompat.getColor(this, R.color.white));
            toolbar.setTitleTextColor(ContextCompat.getColor(this, R.color.white));
        }
    }

    private void btnClick() {

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent;

                if (view.getId() == R.id.btnCategory1) {
                    Toast.makeText(MainActivity.this, "GK Button Clicked", Toast.LENGTH_SHORT).show();
                    intent = new Intent(MainActivity.this, GkActivity.class);
                    startActivity(intent);

                } else if (view.getId() == R.id.btnCategory2) {
                    Toast.makeText(MainActivity.this, "Current Button Clicked", Toast.LENGTH_SHORT).show();
                    intent = new Intent(MainActivity.this, CurrentActivity.class);
                    startActivity(intent);
                } else {
                    return;
                }

                startActivity(intent);
            }
        };

        btn.setOnClickListener(listener);
        btn1.setOnClickListener(listener);
    }

}