package com.example.quizzapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView txtQuestion;
    RadioGroup radioGroup;
    RadioButton option1, option2, option3, option4;
    Button btnNext;

    ArrayList<Question> questions;
    int currentQuestion = 0;
    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtQuestion = findViewById(R.id.txtQuestion);
        radioGroup = findViewById(R.id.radioGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        btnNext = findViewById(R.id.btnNext);

        questions = new ArrayList<>();

        questions.add(new Question(
                "Which country is known as the Land of the Rising Sun?",
                new String[]{"China", "Japan", "Thailand", "South Korea"},
                1));

        questions.add(new Question(
                "What is the largest ocean on Earth?",
                new String[]{"Atlantic Ocean", "Indian Ocean", "Pacific Ocean", "Arctic Ocean"},
                2));

        questions.add(new Question(
                "Who wrote the Indian National Anthem?",
                new String[]{"Bankim Chandra Chatterjee", "Rabindranath Tagore", "Sarojini Naidu", "Subhas Chandra Bose"},
                1));

        questions.add(new Question(
                "Which planet is called the Morning Star?",
                new String[]{"Venus", "Mars", "Mercury", "Jupiter"},
                0));

        questions.add(new Question(
                "How many players are there in a cricket team?",
                new String[]{"9", "10", "11", "12"},
                2));

        questions.add(new Question(
                "What is the capital city of Australia?",
                new String[]{"Sydney", "Melbourne", "Canberra", "Perth"},
                2));

        questions.add(new Question(
                "Which gas do plants absorb from the atmosphere?",
                new String[]{"Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"},
                2));

        questions.add(new Question(
                "Who is known as the Father of Computers?",
                new String[]{"Alan Turing", "Charles Babbage", "Bill Gates", "Steve Jobs"},
                1));

        questions.add(new Question(
                "Which is the smallest continent in the world?",
                new String[]{"Europe", "Antarctica", "Australia", "South America"},
                2));

        questions.add(new Question(
                "What is the national bird of India?",
                new String[]{"Parrot", "Peacock", "Sparrow", "Eagle"},
                1));

        loadQuestion();

        btnNext.setOnClickListener(v -> {

            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(MainActivity.this,
                        "Please select an answer",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedIndex =
                    radioGroup.indexOfChild(findViewById(selectedId));

            if (selectedIndex ==
                    questions.get(currentQuestion).correctAnswer) {
                score++;
            }

            currentQuestion++;

            if (currentQuestion < questions.size()) {
                loadQuestion();
            } else {

                Intent intent =
                        new Intent(MainActivity.this,
                                ResultActivity.class);

                intent.putExtra("score", score);
                intent.putExtra("total", questions.size());

                startActivity(intent);
                finish();
            }
        });
    }

    private void loadQuestion() {

        Question q = questions.get(currentQuestion);

        txtQuestion.setText(q.question);

        option1.setText(q.options[0]);
        option2.setText(q.options[1]);
        option3.setText(q.options[2]);
        option4.setText(q.options[3]);

        radioGroup.clearCheck();
    }
}