package com.chandan.lab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SurveyActivity extends AppCompatActivity {

    RadioGroup rgQ1, rgQ2, rgQ3, rgQ4, rgQ5, rgQ6;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey);

        rgQ1 = findViewById(R.id.rgQ1);
        rgQ2 = findViewById(R.id.rgQ2);
        rgQ3 = findViewById(R.id.rgQ3);
        rgQ4 = findViewById(R.id.rgQ4);
        rgQ5 = findViewById(R.id.rgQ5);
        rgQ6 = findViewById(R.id.rgQ6);

        btnSubmit = findViewById(R.id.btnSubmitSurvey);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int id1 = rgQ1.getCheckedRadioButtonId();
                int id2 = rgQ2.getCheckedRadioButtonId();
                int id3 = rgQ3.getCheckedRadioButtonId();
                int id4 = rgQ4.getCheckedRadioButtonId();
                int id5 = rgQ5.getCheckedRadioButtonId();
                int id6 = rgQ6.getCheckedRadioButtonId();

                String a1 = (id1 == -1) ? "Not Answered" : ((RadioButton)findViewById(id1)).getText().toString();
                String a2 = (id2 == -1) ? "Not Answered" : ((RadioButton)findViewById(id2)).getText().toString();
                String a3 = (id3 == -1) ? "Not Answered" : ((RadioButton)findViewById(id3)).getText().toString();
                String a4 = (id4 == -1) ? "Not Answered" : ((RadioButton)findViewById(id4)).getText().toString();
                String a5 = (id5 == -1) ? "Not Answered" : ((RadioButton)findViewById(id5)).getText().toString();
                String a6 = (id6 == -1) ? "Not Answered" : ((RadioButton)findViewById(id6)).getText().toString();

                Toast.makeText(
                        SurveyActivity.this,
                        "Q1: " + a1 + "\n" +
                                "Q2: " + a2 + "\n" +
                                "Q3: " + a3 + "\n" +
                                "Q4: " + a4 + "\n" +
                                "Q5: " + a5 + "\n" +
                                "Q6: " + a6,
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}
