package com.chandan.lab;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SurveyResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey_result);

        TextView txtResult = findViewById(R.id.txtResult);

        String result = getIntent().getStringExtra("result");
        txtResult.setText(result);
    }
}
