package com.example.quizzapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView txtResult = findViewById(R.id.txtResult);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);

        double percentage = (score * 100.0) / total;

        txtResult.setText(
                "Quiz Completed!\n\n" +
                        "Your Score: " + score + "/" + total +
                        "\nPercentage: " + String.format("%.0f", percentage) + "%"
        );
    }
}