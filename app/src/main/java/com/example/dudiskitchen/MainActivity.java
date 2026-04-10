package com.example.dudiskitchen;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNama;
    RadioGroup rgTipe;
    CheckBox cbPedas, cbAlat;
    Button btnPesan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama = findViewById(R.id.etNama);
        rgTipe = findViewById(R.id.rgTipe);
        cbPedas = findViewById(R.id.cbPedas);
        cbAlat = findViewById(R.id.cbAlat);
        btnPesan = findViewById(R.id.btnPesan);

        btnPesan.setOnClickListener(v -> {

            String nama = etNama.getText().toString().trim();

            // VALIDASI
            if (nama.isEmpty()) {
                etNama.setError("Nama wajib diisi!");
                Toast.makeText(this, "Gagal! Nama kosong", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = rgTipe.getCheckedRadioButtonId();
            String tipe = "Belum dipilih";

            if (selectedId != -1) {
                RadioButton selected = findViewById(selectedId);
                tipe = selected.getText().toString();
            }

            String tambahan = "";
            if (cbPedas.isChecked()) tambahan += "Pedas ";
            if (cbAlat.isChecked()) tambahan += "Alat Makan ";
            if (tambahan.isEmpty()) tambahan = "Tidak ada";

            String hasil = "Nama: " + nama +
                    "\nTipe: " + tipe +
                    "\nTambahan: " + tambahan;

            new AlertDialog.Builder(this)
                    .setTitle("Konfirmasi Pesanan")
                    .setMessage(hasil)
                    .setPositiveButton("PROSES", (d, w) ->
                            Toast.makeText(this, "Pesanan Diproses!", Toast.LENGTH_SHORT).show())
                    .setNegativeButton("BATAL", null)
                    .show();
        });
    }
}