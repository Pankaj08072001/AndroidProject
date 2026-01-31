package com.example.testtwo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

public class GkActivity extends AppCompatActivity {

    private Toolbar toolbar2;
    private Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gkactivity);

        initViews();
        setUpToolbar();
      //  btnClick();
    }

    private void initViews() {
        toolbar2 = findViewById(R.id.toolbar2);
        btn = findViewById(R.id.button);
    }

    private void setUpToolbar() {
        setSupportActionBar(toolbar2);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("GKActivity");
            getSupportActionBar().setDisplayShowTitleEnabled(true);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        toolbar2.setTitleTextColor(
                ContextCompat.getColor(this, R.color.white)
        );

        if (toolbar2.getNavigationIcon() != null) {
            toolbar2.getNavigationIcon().setTint(
                    ContextCompat.getColor(this, R.color.white)
            );
        }

        toolbar2.setNavigationOnClickListener(v -> finish());
    }

//    private void btnClick() {
//        btn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                finish();
//            }
//        });
//
//    }
}

