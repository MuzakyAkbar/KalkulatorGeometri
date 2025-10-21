package com.example.kalkulatorgeometri;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.textfield.TextInputEditText;

import java.text.DecimalFormat;

public class SegitigaActivity extends AppCompatActivity implements View.OnClickListener {

    private TextInputEditText etAlas;
    private TextInputEditText etTinggi;
    private Button btnHitung;
    private Button btnReset;
    private TextView tvHasil;
    private DecimalFormat decimalFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segitiga);

        // Set title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Luas Segitiga");
        }

        // Inisialisasi komponen
        etAlas = findViewById(R.id.et_alas);
        etTinggi = findViewById(R.id.et_tinggi);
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
            hitungLuasSegitiga();
        } else if (id == R.id.btn_reset) {
            resetForm();
        }
    }

    private void hitungLuasSegitiga() {
        String alasStr = etAlas.getText().toString().trim();
        String tinggiStr = etTinggi.getText().toString().trim();

        if (alasStr.isEmpty() || tinggiStr.isEmpty()) {
            Toast.makeText(this, "Mohon isi semua field", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double alas = Double.parseDouble(alasStr);
            double tinggi = Double.parseDouble(tinggiStr);

            if (alas <= 0 || tinggi <= 0) {
                Toast.makeText(this, "Nilai harus lebih besar dari 0", Toast.LENGTH_SHORT).show();
                return;
            }

            // Rumus luas segitiga: L = 1/2 × alas × tinggi
            double luas = 0.5 * alas * tinggi;

            String hasil = "Hasil Perhitungan:\n" +
                    "Alas = " + decimalFormat.format(alas) + " cm\n" +
                    "Tinggi = " + decimalFormat.format(tinggi) + " cm\n" +
                    "Luas = " + decimalFormat.format(luas) + " cm²";

            tvHasil.setText(hasil);
            tvHasil.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Mohon masukkan angka yang valid", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetForm() {
        etAlas.setText("");
        etTinggi.setText("");
        tvHasil.setVisibility(View.GONE);
        etAlas.requestFocus();
    }
}