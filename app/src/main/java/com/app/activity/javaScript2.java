package com.app.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class javaScript2 extends AppCompatActivity {
    Button mybutton2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_java_script2);


        mybutton2 = findViewById(R.id.button2); // assume button1 exists in activity_main.xml

        mybutton2.setOnClickListener(v -> {
            Intent intent = new Intent(javaScript2.this, javaScript3.class);
            startActivity(intent);
        });
    }
}
