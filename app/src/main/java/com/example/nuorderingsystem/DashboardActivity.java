package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.button.MaterialButton;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.tvWelcome);
        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtWelcome.setText("Welcome, " + username + "!");

        CheckBox cbIphone17ProMax = findViewById(R.id.cbIphone17ProMax);
        CheckBox cbIpad = findViewById(R.id.cbIpad);
        CheckBox cbMacbook = findViewById(R.id.cbMacbook);
        CheckBox cbAirpods = findViewById(R.id.cbAirpods);
        CheckBox cbImac = findViewById(R.id.cbImac);
        MaterialButton btnViewOrder = findViewById(R.id.btnViewOrder);

        btnViewOrder.setOnClickListener(v -> {
            StringBuilder selectedItems = new StringBuilder();
            int total = 0;

            if (cbIphone17ProMax.isChecked()) {
                selectedItems.append("• Iphone 17 Pro Max - ₱80,000\n");
                total += 80000;
            }
            if (cbIpad.isChecked()) {
                selectedItems.append("• Ipad - ₱70,000\n");
                total += 70000;
            }
            if (cbMacbook.isChecked()) {
                selectedItems.append("• Macbook - ₱150,000\n");
                total += 150000;
            }
            if (cbAirpods.isChecked()) {
                selectedItems.append("• Airpods - ₱16,000\n");
                total += 16000;
            }
            if (cbImac.isChecked()) {
                selectedItems.append("• IMac - ₱200,000\n");
                total += 200000;
            }

            if (selectedItems.length() == 0) {
                Toast.makeText(this, "Please select at least one gadget first.", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(DashboardActivity.this, DashboardActivity2.class);
            intent.putExtra("order_items", selectedItems.toString().trim());
            intent.putExtra("order_total", String.format("Total: ₱%,d", total));
            startActivity(intent);
        });
    }
}