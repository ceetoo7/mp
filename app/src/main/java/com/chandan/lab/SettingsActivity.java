package com.chandan.lab;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.home) {
            startActivity(new Intent(this, HomeActivity.class));
        }
        else if (id == R.id.settings) {
            startActivity(new Intent(this, SettingsActivity.class));
        }
        else if (id == R.id.about) {
            startActivity(new Intent(this, AboutActivity.class));
        }
        else if (id == R.id.exit) {
            finish();
        }

        return true;
    }
}
