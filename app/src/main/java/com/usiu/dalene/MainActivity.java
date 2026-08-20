package com.usiu.dalene;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // UI components
    private Button falseButton;
    private Button trueButton;
    private Button nextButton;
    private Button prevButton;
    private TextView questionTextView;
    private TextView answerTextView;

    // Index of the question currently on screen
    private int currentQuestionIndex = 0;

    // Number of questions answered correctly
    private int correct = 0;

    // Tracks which questions have already been answered so the score
    // can't be inflated by answering the same question twice
    private boolean[] answered;

    // The questions and their correct answers
    private final Question[] questionBank = {
            new Question(R.string.question_1, true),
            new Question(R.string.question_2, false),
            new Question(R.string.question_3, true),
            new Question(R.string.question_4, false),
            new Question(R.string.question_5, false),
            new Question(R.string.question_6, true)
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        answered = new boolean[questionBank.length];

        questionTextView = findViewById(R.id.question_text_view);
        answerTextView = findViewById(R.id.answer_text_view);
        trueButton = findViewById(R.id.true_button);
        falseButton = findViewById(R.id.false_button);
        nextButton = findViewById(R.id.next_button);
        prevButton = findViewById(R.id.prev_button);

        updateQuestion();

        trueButton.setOnClickListener(v -> checkAnswer(true));
        falseButton.setOnClickListener(v -> checkAnswer(false));

        nextButton.setOnClickListener(v -> {
            if (currentQuestionIndex < questionBank.length - 1) {
                currentQuestionIndex++;
                updateQuestion();
            } else {
                showScore();
            }
        });

        prevButton.setOnClickListener(v -> {
            if (currentQuestionIndex > 0) {
                currentQuestionIndex--;
                updateQuestion();
            }
        });
    }

    // Displays the question at currentQuestionIndex
    private void updateQuestion() {
        questionTextView.setText(questionBank[currentQuestionIndex].getTextResId());
        answerTextView.setVisibility(View.INVISIBLE);
        prevButton.setEnabled(currentQuestionIndex > 0);

        boolean alreadyAnswered = answered[currentQuestionIndex];
        trueButton.setEnabled(!alreadyAnswered);
        falseButton.setEnabled(!alreadyAnswered);
    }

    // Checks the user's answer and shows feedback
    private void checkAnswer(boolean userChoseTrue) {
        boolean answerIsTrue = questionBank[currentQuestionIndex].isAnswerTrue();

        if (!answered[currentQuestionIndex]) {
            answered[currentQuestionIndex] = true;
            if (userChoseTrue == answerIsTrue) {
                correct++;
            }
        }

        answerTextView.setText(userChoseTrue == answerIsTrue
                ? R.string.correct_text
                : R.string.incorrect_text);
        answerTextView.setVisibility(View.VISIBLE);

        trueButton.setEnabled(false);
        falseButton.setEnabled(false);
    }

    // Replaces the question screen with the final score
    private void showScore() {
        trueButton.setVisibility(View.GONE);
        falseButton.setVisibility(View.GONE);
        nextButton.setVisibility(View.GONE);
        prevButton.setVisibility(View.GONE);
        answerTextView.setVisibility(View.INVISIBLE);

        questionTextView.setText(getString(R.string.score_format, correct, questionBank.length));
    }
}
