package com.example.s72375_lab3_task2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText edtName;
    private Button btnHello;
    private Button btnCount;
    private TextView txtResult;
    private TextView txtClickCount;
    private int clickCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI objects
        edtName = findViewById(R.id.edtName);
        btnHello = findViewById(R.id.btnHello);
        btnCount = findViewById(R.id.btnCount);
        txtResult = findViewById(R.id.txtResult);
        txtClickCount = findViewById(R.id.txtClickCount);

        // Attach Java Event Listener for Hello button
        btnHello.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString().trim();

                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter your name", Toast.LENGTH_SHORT).show();
                } else {
                    txtResult.setText("Hello, " + name + "!");
                }
            }
        });

        // Attach Java Event Listener for Count button
        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clickCount++;
                txtClickCount.setText("Clicks: " + clickCount);

                if (clickCount == 5) {
                    Toast.makeText(MainActivity.this, "You clicked 5 times!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}