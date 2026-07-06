package com.kelompok9.tracker.laundry.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kelompok9.tracker.laundry.R;
import com.kelompok9.tracker.laundry.data.LayananModel;
import com.kelompok9.tracker.laundry.utils.FormatUtil;

import java.util.List;

public class AdapterLayanan extends RecyclerView.Adapter<AdapterLayanan.ViewHolder>{
    private final List<LayananModel> list;

    public AdapterLayanan(List<LayananModel> list) { this.list = list; }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layanan, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LayananModel item = list.get(position);
        holder.tvNama.setText(item.getNama());
        holder.imgLayanan.setImageResource(item.getIkon());

        String hargaFormatted = FormatUtil.formatRupiah(item.getHarga()) + " / " + item.getSatuan();
        holder.tvHarga.setText(hargaFormatted);

        holder.itemView.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(v.getContext(), ActivityDetailLayanan.class);


            intent.putExtra("NAMA_LAYANAN", item.getNama());
            intent.putExtra("HARGA_LAYANAN", hargaFormatted);
            intent.putExtra("IKON_LAYANAN", item.getIkon());

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvHarga;
        ImageView imgLayanan; // Memperkenalkan variabel ImageView ke sistem

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tv_nama_layanan);
            tvHarga = itemView.findViewById(R.id.tv_harga_layanan);
            imgLayanan = itemView.findViewById(R.id.img_layanan); // Menghubungkan id XML
        }
    }
}