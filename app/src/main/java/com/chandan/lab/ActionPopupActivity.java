package com.chandan.lab;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ActionPopupActivity extends AppCompatActivity {

    EditText num1, num2, result;
    Button actionBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_action_popup);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        result = findViewById(R.id.result);
        actionBtn = findViewById(R.id.actionBtn);

        // make result non-typeable
        result.setFocusable(false);
        result.setClickable(false);

        actionBtn.setOnClickListener(v -> showPopup(v));
    }

    private void showPopup(View view) {

        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.getMenuInflater().inflate(R.menu.popup_menu, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(item -> {

            if (num1.getText().toString().isEmpty() ||
                    num2.getText().toString().isEmpty()) {

                Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show();
                return true;
            }

            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num2.getText().toString());
            double res = 0;

            int id = item.getItemId();

            if (id == R.id.add) {
                res = a + b;
            } else if (id == R.id.sub) {
                res = a - b;
            } else if (id == R.id.mul) {
                res = a * b;
            } else if (id == R.id.div) {
                if (b == 0) {
                    result.setText("Cannot divide by 0");
                    return true;
                }
                res = a / b;
            } else if (id == R.id.mod) {
                res = a % b;
            }

            result.setText(String.valueOf(res));
            return true;
        });

        popupMenu.show();
    }
}
