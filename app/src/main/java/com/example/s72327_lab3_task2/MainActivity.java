package com.example.s72327_lab3_task2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // Variables for "Say Hello"
    private EditText edtName;
    private Button btnHello;
    private TextView txtResult;

    // Variables for "Count Clicks" (Step 5)
    private Button btnCount;
    private TextView txtCount;
    private int clickCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link "Say Hello" UI objects
        edtName = findViewById(R.id.edtName);
        btnHello = findViewById(R.id.btnHello);
        txtResult = findViewById(R.id.txtResult);

        // Link "Count Clicks" UI objects (Step 5)
        btnCount = findViewById(R.id.btnCount);
        txtCount = findViewById(R.id.txtCount);

        // Listener for btnHello (Step 4)
        btnHello.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString().trim();
                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter your name",
                            Toast.LENGTH_SHORT).show();
                } else {
                    txtResult.setText("Hello, " + name + "!");
                }
            }
        });

        // Listener for btnCount (Step 5)
        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // i. Increase clickCount by 1
                clickCount++;

                // ii. Update the TextView
                txtCount.setText("Clicks: " + clickCount);

                // iii. Show a Toast message when the count reaches 5
                if (clickCount == 5) {
                    Toast.makeText(MainActivity.this,
                            "You clicked 5 times!",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}