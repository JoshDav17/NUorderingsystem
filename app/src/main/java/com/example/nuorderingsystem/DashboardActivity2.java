package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.button.MaterialButton;

public class DashboardActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard2);

        TextView tvOrderItems = findViewById(R.id.tvOrderItems);
        TextView tvOrderTotal = findViewById(R.id.tvOrderTotal);
        MaterialButton btnShareOrder = findViewById(R.id.btnShareOrder);

        String itemsSummary = getIntent().getStringExtra("order_items");
        String totalSummary = getIntent().getStringExtra("order_total");

        tvOrderItems.setText(itemsSummary);
        tvOrderTotal.setText(totalSummary);

        btnShareOrder.setOnClickListener(v -> {
            String shareText = "NU Ordering System - Order Summary\n\n"
                    + itemsSummary + "\n\n" + totalSummary;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(shareIntent, "Share Order"));
        });

        
        btnShareOrder.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity2.this, DashboardActivity3.class);
            intent.putExtra("order_items", itemsSummary);
            intent.putExtra("order_total", totalSummary);
            startActivity(intent);
        });




    }
}