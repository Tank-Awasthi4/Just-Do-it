package com.example.justdoit;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.justdoit.Model.ToDoModel;
import com.example.justdoit.Utils.DatabaseHandler;

import java.util.List;

public class ProgressTrackerActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView progressPercentage;
    private TextView feedbackTextView;
    private DatabaseHandler db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress_tracker);

        progressBar = findViewById(R.id.progressBar);
        progressPercentage = findViewById(R.id.progressPercentage);
        feedbackTextView = findViewById(R.id.feedbackTextView);

        db = new DatabaseHandler(this);
        db.openDatabase();

        updateProgress();
    }

    private void updateProgress() {
        List<ToDoModel> allTasks = db.getAllTasks();
        int totalTasks = allTasks.size();
        int completedTasks = 0;

        for (ToDoModel task : allTasks) {
            if (task.getStatus() == 1) {
                completedTasks++;
            }
        }

        if (totalTasks == 0) {
            progressBar.setProgress(0);
            progressPercentage.setText("0%");
            feedbackTextView.setText("Add your first task to start tracking progress!");
            return;
        }

        int percentage = (int) ((float) completedTasks / totalTasks * 100);
        progressBar.setProgress(percentage);
        progressPercentage.setText(percentage + "%");

        String feedback;
        if (percentage >= 100) {
            feedback = "Congratulations! You've completed all your tasks. You're a true champion!";
        } else if (percentage >= 70) {
            feedback = "Great progress! You are on your way to success.";
        } else if (percentage >= 50) {
            feedback = "You're halfway there! Keep pushing to reach your goals.";
        } else if (percentage >= 30) {
            feedback = "You've made a start! Every small step counts. Keep going.";
        } else {
            feedback = "It seems you are just getting started. Don't worry, every journey begins with a single step. Let's make today productive!";
        }
        feedbackTextView.setText(feedback);
    }
}
