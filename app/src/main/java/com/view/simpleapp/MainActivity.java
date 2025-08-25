package com.view.simpleapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etName = findViewById(R.id.etName);
        Button btnHello = findViewById(R.id.btnHello);
        TextView tvResult = findViewById(R.id.tvResult);

        btnHello.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (!name.isEmpty()) {
                tvResult.setText("Hello, " + name + " 👋");
            } else {
                tvResult.setText("Please enter your name.");
            }
        });
    }
}
