package com.example.kalkulatorgeometri;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.textfield.TextInputEditText;

import java.text.DecimalFormat;

public class PersegiActivity extends AppCompatActivity implements View.OnClickListener {

    private TextInputEditText etSisi;
    private Button btnHitung;
    private Button btnReset;
    private TextView tvHasil;
    private DecimalFormat decimalFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_persegi);

        // Set title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Luas Persegi");
        }

        // Inisialisasi komponen
        etSisi = findViewById(R.id.et_sisi);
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
            hitungLuasPersegi();
        } else if (id == R.id.btn_reset) {
            resetForm();
        }
    }

    private void hitungLuasPersegi() {
        String sisiStr = etSisi.getText().toString().trim();

        if (sisiStr.isEmpty()) {
            Toast.makeText(this, "Mohon isi field sisi", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double sisi = Double.parseDouble(sisiStr);

            if (sisi <= 0) {
                Toast.makeText(this, "Nilai sisi harus lebih besar dari 0", Toast.LENGTH_SHORT).show();
                return;
            }

            // Rumus luas persegi: L = sisi × sisi
            double luas = sisi * sisi;

            String hasil = "Hasil Perhitungan:\n" +
                    "Sisi = " + decimalFormat.format(sisi) + " cm\n" +
                    "Luas = " + decimalFormat.format(luas) + " cm²";

            tvHasil.setText(hasil);
            tvHasil.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Mohon masukkan angka yang valid", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetForm() {
        etSisi.setText("");
        tvHasil.setVisibility(View.GONE);
        etSisi.requestFocus();
    }
}