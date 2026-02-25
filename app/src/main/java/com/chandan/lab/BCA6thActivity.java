package com.chandan.lab;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.util.ArrayList;

public class BCA6thActivity extends AppCompatActivity {

    EditText etRoll, etName, etBatch, etCourse;
    Button btnAdd, btnUpdate, btnDelete;
    RecyclerView recyclerView;
    DatabaseHelper db;
    ArrayList<Student> students;
    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bca6th);

        db = new DatabaseHelper(this);

        etRoll = findViewById(R.id.etRoll);
        etName = findViewById(R.id.etName);
        etBatch = findViewById(R.id.etBatch);
        etCourse = findViewById(R.id.etCourse);

        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadData();

        btnAdd.setOnClickListener(v -> {
            int roll = Integer.parseInt(etRoll.getText().toString());
            String name = etName.getText().toString();
            String batch = etBatch.getText().toString();
            String course = etCourse.getText().toString();

            if(db.insertStudent(roll, name, batch, course)){
                Toast.makeText(this, "Inserted", Toast.LENGTH_SHORT).show();
                loadData();
            } else Toast.makeText(this, "Error inserting", Toast.LENGTH_SHORT).show();
        });

        btnUpdate.setOnClickListener(v -> {
            int roll = Integer.parseInt(etRoll.getText().toString());
            String name = etName.getText().toString();
            String batch = etBatch.getText().toString();
            String course = etCourse.getText().toString();

            if(db.updateStudent(roll, name, batch, course)){
                Toast.makeText(this, "Updated", Toast.LENGTH_SHORT).show();
                loadData();
            } else Toast.makeText(this, "Error updating", Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            int roll = Integer.parseInt(etRoll.getText().toString());
            if(db.deleteStudent(roll)){
                Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
                loadData();
            } else Toast.makeText(this, "Error deleting", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadData(){
        students = db.getAllStudents();
        adapter = new StudentAdapter(students, student -> {
            // Fill form when item clicked
            etRoll.setText(String.valueOf(student.getRoll()));
            etName.setText(student.getName());
            etBatch.setText(student.getBatch());
            etCourse.setText(student.getCourse());
        });
        recyclerView.setAdapter(adapter);
    }
}
