package com.example.calculator;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText text1;
    Button equal, ac, nine, plus, six, seven, eight, minus,
            five, four, three, multiply, zero, one, two, divide;
    double num1, num2, result;
    String operator = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        text1 = findViewById(R.id.text1);

        equal = findViewById(R.id.equal);
        ac = findViewById(R.id.ac);
        nine = findViewById(R.id.nine);
        plus = findViewById(R.id.plus);

        six = findViewById(R.id.six);
        seven = findViewById(R.id.seven);
        eight = findViewById(R.id.eight);
        minus = findViewById(R.id.minus);

        five = findViewById(R.id.five);
        four = findViewById(R.id.four);
        three = findViewById(R.id.three);
        multiply = findViewById(R.id.multiply);

        zero = findViewById(R.id.zero);
        one = findViewById(R.id.one);
        two = findViewById(R.id.two);
        divide = findViewById(R.id.divide);
    //Button logic

        nine.setOnClickListener(v -> {
            text1.append("9");
        });

        eight.setOnClickListener(v -> {
            text1.append("8");
        });

        seven.setOnClickListener(v -> {
            text1.append("7");
        });

        six.setOnClickListener(v -> {
            text1.append("6");
        });

        five.setOnClickListener(v -> {
            text1.append("5");
        });

        four.setOnClickListener(v -> {
            text1.append("4");
        });

        three.setOnClickListener(v -> {
            text1.append("3");
        });

        two.setOnClickListener(v -> {
            text1.append("2");
        });

        one.setOnClickListener(v -> {
            text1.append("1");
        });

        zero.setOnClickListener(v -> {
            text1.append("0");
        });

        // operator logic
        plus.setOnClickListener(v -> {
            num1 = Double.parseDouble(text1.getText().toString());
            operator = "+";
            text1.append("+");
        });

        minus.setOnClickListener(v -> {
            num1 = Double.parseDouble(text1.getText().toString());
            operator = "-";
            text1.append("-");
        });

        multiply.setOnClickListener(v -> {
            num1 = Double.parseDouble(text1.getText().toString());
            operator = "*";
            text1.append("*");
        });

        divide.setOnClickListener(v -> {
            num1 = Double.parseDouble(text1.getText().toString());
            operator = "/";
            text1.append("/");
        });

        //result
        equal.setOnClickListener(v -> {


            String input = text1.getText().toString();

            String[] values = input.split("[+*/-]");

            num2 = Double.parseDouble(values[1]);

            switch (operator) {

                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        text1.setText("Cannot divide by zero");
                        return;
                    }
                    break;
            }

            text1.setText(String.valueOf(result));
        });

        //clear
        ac.setOnClickListener(v -> {
            text1.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
            operator = "";
        });
    }
}