package com.example.kalkulatorgeometri;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class BangunRuangActivity extends AppCompatActivity implements View.OnClickListener {

    private Button btnPrismaSegitiga;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bangun_ruang);

        // Set title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Bangun Ruang");
        }

        // Inisialisasi button
        btnPrismaSegitiga = findViewById(R.id.btn_prisma_segitiga);

        // Set click listener
        btnPrismaSegitiga.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn_prisma_segitiga) {
            Intent intent = new Intent(BangunRuangActivity.this, PrismaSegitigaActivity.class);
            startActivity(intent);
        }
    }
}