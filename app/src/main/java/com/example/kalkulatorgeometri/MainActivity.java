package com.example.kalkulatorgeometri;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private Button btnBangunDatar;
    private Button btnBangunRuang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Kalkulator Geometri");
        }

        // Inisialisasi button
        btnBangunDatar = findViewById(R.id.btn_bangun_datar);
        btnBangunRuang = findViewById(R.id.btn_bangun_ruang);

        // Set click listener
        btnBangunDatar.setOnClickListener(this);
        btnBangunRuang.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn_bangun_datar) {
            Intent intent = new Intent(MainActivity.this, BangunDatarActivity.class);
            startActivity(intent);
        } else if (id == R.id.btn_bangun_ruang) {
            Intent intent = new Intent(MainActivity.this, BangunRuangActivity.class);
            startActivity(intent);
        }
    }
}