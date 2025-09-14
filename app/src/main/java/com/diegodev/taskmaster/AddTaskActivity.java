package com.diegodev.taskmaster;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;

public class AddTaskActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ProgressBar progressBar;
        CheckBox cbCompletada;


        progressBar = findViewById(R.id.progressBar);
        cbCompletada = findViewById(R.id.cbCompletada);

        // Cuando se marca la casilla, la barra se llena
        cbCompletada.setOnCheckedChangeListener((buttonView, isChecked) -> {
            progressBar.setProgress(isChecked ? 100 : 0);
        });
    }

}

