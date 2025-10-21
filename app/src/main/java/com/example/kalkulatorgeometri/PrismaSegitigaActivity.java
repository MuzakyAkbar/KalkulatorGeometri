package com.example.kalkulatorgeometri;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.textfield.TextInputEditText;

import java.text.DecimalFormat;

public class PrismaSegitigaActivity extends AppCompatActivity implements View.OnClickListener {

    private TextInputEditText etAlasSegitiga;
    private TextInputEditText etTinggiSegitiga;
    private TextInputEditText etTinggiPrisma;
    private Button btnHitung;
    private Button btnReset;
    private TextView tvHasil;
    private DecimalFormat decimalFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prisma_segitiga);

        // Set title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Volume Prisma Segitiga");
        }

        // Inisialisasi komponen
        etAlasSegitiga = findViewById(R.id.et_alas_segitiga);
        etTinggiSegitiga = findViewById(R.id.et_tinggi_segitiga);
        etTinggiPrisma = findViewById(R.id.et_tinggi_prisma);
        btnHitung = findViewById(R.id.btn_hitung);
        btnReset = findViewById(R.id.btn_reset);
        tvHasil = findViewById(R.id.tv_hasil);

        // Set click listener
        btnHitung.setOnClickListener(this);
        btnReset.setOnClickListener(this);

        // Format decimal
        decimalFormat = new DecimalFormat("#.##");
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn_hitung) {
            hitungVolumePrismaSegitiga();
        } else if (id == R.id.btn_reset) {
            resetForm();
        }
    }

    private void hitungVolumePrismaSegitiga() {
        String alasSegitigaStr = etAlasSegitiga.getText().toString().trim();
        String tinggiSegitigaStr = etTinggiSegitiga.getText().toString().trim();
        String tinggiPrismaStr = etTinggiPrisma.getText().toString().trim();

        if (alasSegitigaStr.isEmpty() || tinggiSegitigaStr.isEmpty() || tinggiPrismaStr.isEmpty()) {
            Toast.makeText(this, "Mohon isi semua field", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double alasSegitiga = Double.parseDouble(alasSegitigaStr);
            double tinggiSegitiga = Double.parseDouble(tinggiSegitigaStr);
            double tinggiPrisma = Double.parseDouble(tinggiPrismaStr);

            if (alasSegitiga <= 0 || tinggiSegitiga <= 0 || tinggiPrisma <= 0) {
                Toast.makeText(this, "Semua nilai harus lebih besar dari 0", Toast.LENGTH_SHORT).show();
                return;
            }

            // Rumus volume prisma segitiga: V = Luas Alas × Tinggi Prisma
            // Luas alas (segitiga) = 1/2 × alas × tinggi
            double luasAlas = 0.5 * alasSegitiga * tinggiSegitiga;
            double volume = luasAlas * tinggiPrisma;

            String hasil = "Hasil Perhitungan:\n" +
                    "Alas Segitiga = " + decimalFormat.format(alasSegitiga) + " cm\n" +
                    "Tinggi Segitiga = " + decimalFormat.format(tinggiSegitiga) + " cm\n" +
                    "Tinggi Prisma = " + decimalFormat.format(tinggiPrisma) + " cm\n" +
                    "Luas Alas = " + decimalFormat.format(luasAlas) + " cm²\n" +
                    "Volume = " + decimalFormat.format(volume) + " cm³";

            tvHasil.setText(hasil);
            tvHasil.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Mohon masukkan angka yang valid", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetForm() {
        etAlasSegitiga.setText("");
        etTinggiSegitiga.setText("");
        etTinggiPrisma.setText("");
        tvHasil.setVisibility(View.GONE);
        etAlasSegitiga.requestFocus();
    }
}