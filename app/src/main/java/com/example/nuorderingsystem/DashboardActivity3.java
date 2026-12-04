package com.example.nuorderingsystem;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.button.MaterialButton;

public class DashboardActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard3);

        String itemsSummary = getIntent().getStringExtra("order_items");
        String totalSummary = getIntent().getStringExtra("order_total");

        String fullOrderText = "NU Ordering System - Order Summary\n\n"
                + itemsSummary + "\n\n" + totalSummary;

        MaterialButton btnMessages = findViewById(R.id.btnMessages);
        MaterialButton btnEmail = findViewById(R.id.btnEmail);
        MaterialButton btnOtherApps = findViewById(R.id.btnOtherApps);

        // 1. Open Messages App
        btnMessages.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("smsto:"));
            intent.putExtra("sms_body", fullOrderText);
            startActivity(intent);
        });

        // 2. Open Email App
        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "NU Ordering System - Order Summary");
            intent.putExtra(Intent.EXTRA_TEXT, fullOrderText);
            startActivity(intent);
        });

        // 3. Open System Apps List
        btnOtherApps.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, fullOrderText);
            startActivity(Intent.createChooser(shareIntent, "Share Order"));
        });
    }
}