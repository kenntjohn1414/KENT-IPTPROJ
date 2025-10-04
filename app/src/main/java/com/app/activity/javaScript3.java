package com.app.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class javaScript3 extends AppCompatActivity {

    Button mybutton3;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_java_script3);


        mybutton3 = findViewById(R.id.button3);

        mybutton3.setOnClickListener(v -> {
            Intent intent = new Intent(javaScript3.this, javascript_1.class);
            startActivity(intent);
        });
    }
}