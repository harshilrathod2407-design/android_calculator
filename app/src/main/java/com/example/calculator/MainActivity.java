
package com.example.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText e1;

    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b10,
            b11, b12, b13, b14, b15, b16, b17, b18, b19, b20;

    double num1, num2, result;
    String operator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        e1 = findViewById(R.id.e1);

        b1 = findViewById(R.id.b1);
        b2 = findViewById(R.id.b2);
        b3 = findViewById(R.id.b3);
        b4 = findViewById(R.id.b4);
        b5 = findViewById(R.id.b5);
        b6 = findViewById(R.id.b6);
        b7 = findViewById(R.id.b7);
        b8 = findViewById(R.id.b8);
        b9 = findViewById(R.id.b9);
        b10 = findViewById(R.id.b10);
        b11 = findViewById(R.id.b11);
        b12 = findViewById(R.id.b12);
        b13 = findViewById(R.id.b13);
        b14 = findViewById(R.id.b14);
        b15 = findViewById(R.id.b15);
        b16 = findViewById(R.id.b16);
        b17 = findViewById(R.id.b17);
        b18 = findViewById(R.id.b18);
        b19 = findViewById(R.id.b19);
        b20 = findViewById(R.id.b20);


        b5.setOnClickListener(v -> e1.append("7"));
        b6.setOnClickListener(v -> e1.append("8"));
        b7.setOnClickListener(v -> e1.append("9"));

        b9.setOnClickListener(v -> e1.append("4"));
        b10.setOnClickListener(v -> e1.append("5"));
        b11.setOnClickListener(v -> e1.append("6"));

        b13.setOnClickListener(v -> e1.append("1"));
        b14.setOnClickListener(v -> e1.append("2"));
        b15.setOnClickListener(v -> e1.append("3"));

        b17.setOnClickListener(v -> e1.append("0"));
        b18.setOnClickListener(v -> e1.append("00"));

        b19.setOnClickListener(v -> {
            if (!e1.getText().toString().contains(".")) {
                e1.append(".");
            }
        });


        b16.setOnClickListener(v -> {
            if (!e1.getText().toString().isEmpty()) {
                num1 = Double.parseDouble(e1.getText().toString());
                operator = "+";
                e1.setText("");
            }
        });


        b12.setOnClickListener(v -> {
            if (!e1.getText().toString().isEmpty()) {
                num1 = Double.parseDouble(e1.getText().toString());
                operator = "-";
                e1.setText("");
            }
        });

        b8.setOnClickListener(v -> {
            if (!e1.getText().toString().isEmpty()) {
                num1 = Double.parseDouble(e1.getText().toString());
                operator = "*";
                e1.setText("");
            }
        });

        b4.setOnClickListener(v -> {
            if (!e1.getText().toString().isEmpty()) {
                num1 = Double.parseDouble(e1.getText().toString());
                operator = "/";
                e1.setText("");
            }
        });


        b20.setOnClickListener(v -> {

            if (!e1.getText().toString().isEmpty()) {

                num2 = Double.parseDouble(e1.getText().toString());

                if (operator.equals("+")) {
                    result = num1 + num2;
                }
                else if (operator.equals("-")) {
                    result = num1 - num2;
                }
                else if (operator.equals("*")) {
                    result = num1 * num2;
                }
                else if (operator.equals("/")) {

                    if (num2 != 0) {
                        result = num1 / num2;
                    }
                    else {
                        e1.setText("Error");
                        return;
                    }
                }

                e1.setText(String.valueOf(result));
            }
        });

        b1.setOnClickListener(v -> {
            e1.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
            operator = "";
        });

        b3.setOnClickListener(v -> {

            String text = e1.getText().toString();

            if (!text.isEmpty()) {
                e1.setText(text.substring(0, text.length() - 1));
            }
        });

        b2.setOnClickListener(v -> {

            if (!e1.getText().toString().isEmpty()) {

                double number = Double.parseDouble(e1.getText().toString());

                result = number / 100;

                e1.setText(String.valueOf(result));
            }
        });

    }
}
