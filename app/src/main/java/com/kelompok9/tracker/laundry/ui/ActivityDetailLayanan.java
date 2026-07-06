package com.kelompok9.tracker.laundry.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.kelompok9.tracker.laundry.R;
import com.kelompok9.tracker.laundry.utils.FormatUtil;


public class ActivityDetailLayanan extends AppCompatActivity {

    private void updateTotalHargaKeLayar() {
        int total = jumlahBarang * hargaAsliLayanan;
        tvTotalHarga.setText(FormatUtil.formatRupiah(total));
    }
    private int jumlahBarang = 1;
    private int hargaAsliLayanan = 0;
    private TextView tvJumlah, tvTotalHarga;
    private String namaLayanan = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_layanan);

        ImageView imgDetail = findViewById(R.id.img_detail_layanan);
        TextView tvNama = findViewById(R.id.tv_detail_nama);
        TextView tvHargaItem = findViewById(R.id.tv_detail_harga);
        TextView tvSatuanKeterangan = findViewById(R.id.tv_satuan_keterangan);
        TextView tvEstimasi = findViewById(R.id.tv_detail_estimasi);

        tvJumlah = findViewById(R.id.tv_jumlah);
        tvTotalHarga = findViewById(R.id.tv_total_harga);

        Button btnPlus = findViewById(R.id.btn_plus);
        Button btnMinus = findViewById(R.id.btn_minus);
        Button btnPesan = findViewById(R.id.btn_pesan_sekarang);
        RadioGroup rgPembayaran = findViewById(R.id.rg_pembayaran);


        namaLayanan = getIntent().getStringExtra("NAMA_LAYANAN");
        String hargaStringFormatted = getIntent().getStringExtra("HARGA_LAYANAN");
        int idIkon = getIntent().getIntExtra("IKON_LAYANAN", 0);

        if (namaLayanan != null) {
            if (namaLayanan.contains("Kering")) { hargaAsliLayanan = 7000; tvSatuanKeterangan.setText("Masukkan total berat (Kg)"); tvEstimasi.setText("2 Hari"); }
            else if (namaLayanan.contains("Setrika")) { hargaAsliLayanan = 10000; tvSatuanKeterangan.setText("Masukkan total berat (Kg)"); tvEstimasi.setText("2 Hari"); }
            else if (namaLayanan.contains("Sepatu")) { hargaAsliLayanan = 35000; tvSatuanKeterangan.setText("Masukkan jumlah (Pasang)"); tvEstimasi.setText("3 Hari"); }
            else if (namaLayanan.contains("Selimut")) { hargaAsliLayanan = 20000; tvSatuanKeterangan.setText("Masukkan jumlah (Lembar)"); tvEstimasi.setText("1 Hari"); }
        }

        // 3. Pasang data teks awal ke Layar
        tvNama.setText(namaLayanan);
        tvHargaItem.setText(hargaStringFormatted);
        if (idIkon != 0) {
            imgDetail.setImageResource(idIkon);
        }

        // Hitung total harga pertama kali dibuka
        updateTotalHargaKeLayar();

        // 4. Logika Tombol Plus (+) diklik
        btnPlus.setOnClickListener(v -> {
            jumlahBarang++;
            tvJumlah.setText(String.valueOf(jumlahBarang));
            updateTotalHargaKeLayar();
        });

        // 5. Logika Tombol Minus (-) diklik
        btnMinus.setOnClickListener(v -> {
            if (jumlahBarang > 1) {
                jumlahBarang--;
                tvJumlah.setText(String.valueOf(jumlahBarang));
                updateTotalHargaKeLayar();
            }
        });

        // 6. Logika Tombol Konfirmasi Pesanan diklik
        btnPesan.setOnClickListener(v -> {
            int idTerpilih = rgPembayaran.getCheckedRadioButtonId();
            if (idTerpilih == -1) {
                Toast.makeText(this, "Pilih metode pembayaran terlebih dahulu!", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton rbTerpilih = findViewById(idTerpilih);
            String metodeBayar = rbTerpilih.getText().toString();

            // Persiapan pindah ke halaman DetailPesananActivity
            android.content.Intent intent = new android.content.Intent(this, ActivityDetailPesanan.class);

            // Opsional: Kirim data pesanan ke halaman baru
            intent.putExtra("NAMA_LAYANAN", namaLayanan);
            intent.putExtra("JUMLAH", jumlahBarang);
            intent.putExtra("METODE", metodeBayar);

            startActivity(intent);
            finish(); // Menutup halaman detail layanan setelah pindah
        });
    }
}
