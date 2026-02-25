package com.chandan.lab;

import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class TodoListActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> todoList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_todo_list);

        listView = findViewById(R.id.listView);

        new FetchData().execute();
    }

    class FetchData extends AsyncTask<Void, Void, String> {

        @Override
        protected String doInBackground(Void... voids) {
            try {
                URL url = new URL("https://jsonplaceholder.typicode.com/todos");
                HttpURLConnection connection =
                        (HttpURLConnection) url.openConnection();

                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(connection.getInputStream()));

                StringBuilder result = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }

                reader.close();
                return result.toString();

            } catch (Exception e) {
                e.printStackTrace();
            }

            return null;
        }

        @Override
        protected void onPostExecute(String s) {
            try {
                JSONArray jsonArray = new JSONArray(s);

                for (int i = 0; i < jsonArray.length(); i++) {

                    JSONObject obj = jsonArray.getJSONObject(i);

                    int id = obj.getInt("id");
                    String title = obj.getString("title");
                    boolean completed = obj.getBoolean("completed");

                    todoList.add(
                            "ID: " + id +
                                     "\nTITLE: " + title +
                                    "\nCOMPLETED: " + completed

                    );
                }

                ArrayAdapter<String> adapter =
                        new ArrayAdapter<>(TodoListActivity.this,
                                android.R.layout.simple_list_item_1,
                                todoList);

                listView.setAdapter(adapter);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
