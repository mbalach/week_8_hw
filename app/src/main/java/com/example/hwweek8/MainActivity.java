package com.example.hwweek8;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText firstNumInput;
    private EditText secNumInput;
    private TextView resultNum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        firstNumInput = findViewById(R.id.firstNumber);
        secNumInput = findViewById(R.id.secondNumber);
        resultNum = findViewById(R.id.outputNumber);

    }

    public void addNums(View view) {


        String firstNumStr = firstNumInput.getText().toString(); // Here I convert the EditText into a string
        String secNumStr = secNumInput.getText().toString(); // Here I convert the EditText into a string

        if (!firstNumStr.isEmpty() && !secNumStr.isEmpty()) {
            int firstIntNum = Integer.parseInt(firstNumStr); // Here I convert the EditText into an int for addition
            int secIntNum = Integer.parseInt(secNumStr); // Here I convert the EditText into an int for addition
            int numSum = firstIntNum + secIntNum;
            resultNum.setText(String.valueOf(numSum)); // Here I convert the int back to String for output
        }
    }

    public void subtractNums(View view) {

        String firstNumStr = firstNumInput.getText().toString(); // Here I convert the EditText into a String
        String secNumStr = secNumInput.getText().toString(); // Here I convert the EditText into a String

        if (!firstNumStr.isEmpty() && !secNumStr.isEmpty()) {
            int firstIntNum = Integer.parseInt(firstNumStr); // Here I convert the EditText into an int for subtraction
            int secIntNum = Integer.parseInt(secNumStr); // Here I convert the EditText into an int for subtraction
            int numDiff = firstIntNum - secIntNum;
            resultNum.setText(String.valueOf(numDiff));  // Here I convert the int back to String for output
        }
    }

    public void multiplyNums(View view) {

        String firstNumStr = firstNumInput.getText().toString(); // Here I convert the EditText into a String
        String secNumStr = secNumInput.getText().toString(); // Here I convert the EditText into a String

        if (!firstNumStr.isEmpty() && !secNumStr.isEmpty()) {
            int firstIntNum = Integer.parseInt(firstNumStr); // Here I convert the EditText into an int for multiplication
            int secIntNum = Integer.parseInt(secNumStr); // Here I convert the EditText into an int for multiplication
            int numProduct = firstIntNum * secIntNum;
            resultNum.setText(String.valueOf(numProduct)); // Here I convert the int back to String for output
        }
    }

    public void divideNums(View view) {

        String firstNumStr = firstNumInput.getText().toString(); // Here I convert the EditText into a String
        String secNumStr = secNumInput.getText().toString(); // Here I convert the EditText into a String

        if (!firstNumStr.isEmpty() && !secNumStr.isEmpty()) {
            int firstIntNum = Integer.parseInt(firstNumStr); // Here I convert the EditText into an int for division
            int secIntNum = Integer.parseInt(secNumStr); // Here I convert the EditText into an int for division
            float numQuotient = (float) firstIntNum / secIntNum;
            resultNum.setText(String.valueOf(numQuotient)); // Here I convert the int back to String for output
        }
    }

}