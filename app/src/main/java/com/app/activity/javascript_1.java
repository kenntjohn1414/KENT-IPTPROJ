package com.app.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class javascript_1 extends AppCompatActivity {
    Button mybutton1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_javascript1);

        mybutton1 = findViewById(R.id.button1); // assume button1 exists in activity_main.xml

        mybutton1.setOnClickListener(v -> {
            Intent intent = new Intent(javascript_1.this, javaScript2.class);
            startActivity(intent);
        });
    }
}