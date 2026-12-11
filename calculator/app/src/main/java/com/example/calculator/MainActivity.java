
package com.example.calculator;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import android.widget.Button;
import android.widget.EditText;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText text1;

    Button equal, ac, nine, plus, six, seven, eight, minus,
            five, four, three, multiply, zero, one, two, divide;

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

        // Number buttons

        nine.setOnClickListener(v -> text1.append("9"));
        eight.setOnClickListener(v -> text1.append("8"));
        seven.setOnClickListener(v -> text1.append("7"));
        six.setOnClickListener(v -> text1.append("6"));
        five.setOnClickListener(v -> text1.append("5"));
        four.setOnClickListener(v -> text1.append("4"));
        three.setOnClickListener(v -> text1.append("3"));
        two.setOnClickListener(v -> text1.append("2"));
        one.setOnClickListener(v -> text1.append("1"));
        zero.setOnClickListener(v -> text1.append("0"));

        // Operator buttons

        plus.setOnClickListener(v -> text1.append("+"));
        minus.setOnClickListener(v -> text1.append("-"));
        multiply.setOnClickListener(v -> text1.append("*"));
        divide.setOnClickListener(v -> text1.append("/"));

        // Equal button

        equal.setOnClickListener(v -> {

            String input = text1.getText().toString();

            try {
                double result = calculate(input);
                text1.setText(String.valueOf(result));
            }
            catch (Exception e) {
                text1.setText("Error");
            }
        });

        // Clear button

        ac.setOnClickListener(v -> text1.setText(""));
    }


    // BODMAS logic

    public double calculate(String input) {

        // Separate numbers and operators

        String[] nums = input.split("[+*/-]");

        ArrayList<Double> numbers = new ArrayList<>();
        ArrayList<Character> operators = new ArrayList<>();

        for (String n : nums) {
            numbers.add(Double.parseDouble(n));
        }

        for (int i = 0; i < input.length(); i++) {

            char ch = input.charAt(i);

            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                operators.add(ch);
            }
        }


        // First priority: Multiplication and Division

        for (int i = 0; i < operators.size(); i++) {

            char op = operators.get(i);

            if (op == '*' || op == '/') {

                double a = numbers.get(i);
                double b = numbers.get(i + 1);

                double ans;

                if (op == '*') {
                    ans = a * b;
                }
                else {

                    if (b == 0) {
                        throw new ArithmeticException();
                    }

                    ans = a / b;
                }

                // Replace the two numbers with the answer

                numbers.set(i, ans);
                numbers.remove(i + 1);

                // Remove the operator

                operators.remove(i);

                i--;
            }
        }


        // Second priority: Addition and Subtraction

        double result = numbers.get(0);

        for (int i = 0; i < operators.size(); i++) {

            char op = operators.get(i);

            if (op == '+') {
                result = result + numbers.get(i + 1);
            }
            else if (op == '-') {
                result = result - numbers.get(i + 1);
            }
        }

        return result;
    }
}
