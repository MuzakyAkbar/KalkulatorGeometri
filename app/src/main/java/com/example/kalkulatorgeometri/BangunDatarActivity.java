package com.example.kalkulatorgeometri;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class BangunDatarActivity extends AppCompatActivity implements View.OnClickListener {

    private Button btnSegitiga;
    private Button btnPersegi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bangun_datar);

        // Set title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Bangun Datar");
        }

        // Inisialisasi button
        btnSegitiga = findViewById(R.id.btn_segitiga);
        btnPersegi = findViewById(R.id.btn_persegi);

        // Set click listener
        btnSegitiga.setOnClickListener(this);
        btnPersegi.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn_segitiga) {
            Intent intent = new Intent(BangunDatarActivity.this, SegitigaActivity.class);
            startActivity(intent);
        } else if (id == R.id.btn_persegi) {
            Intent intent = new Intent(BangunDatarActivity.this, PersegiActivity.class);
            startActivity(intent);
        }
    }
}