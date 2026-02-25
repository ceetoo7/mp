package com.chandan.lab;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private ArrayList<Student> students;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Student student);
    }

    public StudentAdapter(ArrayList<Student> students, OnItemClickListener listener) {
        this.students = students;
        this.listener = listener;
    }

    @Override
    public StudentViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(StudentViewHolder holder, int position) {
        Student s = students.get(position);
        holder.tvRoll.setText("Roll: "+s.getRoll());
        holder.tvName.setText("Name: "+s.getName());
        holder.tvBatch.setText("Batch: "+s.getBatch());
        holder.tvCourse.setText("Course: "+s.getCourse());

        holder.itemView.setOnClickListener(v -> listener.onItemClick(s));
    }

    @Override
    public int getItemCount() { return students.size(); }

    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoll, tvName, tvBatch, tvCourse;
        public StudentViewHolder(View itemView) {
            super(itemView);
            tvRoll = itemView.findViewById(R.id.tvRoll);
            tvName = itemView.findViewById(R.id.tvName);
            tvBatch = itemView.findViewById(R.id.tvBatch);
            tvCourse = itemView.findViewById(R.id.tvCourse);
        }
    }
}
