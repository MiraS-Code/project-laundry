package com.kelompok9.tracker.laundry.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kelompok9.tracker.laundry.R;
import com.kelompok9.tracker.laundry.data.LayananModel;
import java.util.ArrayList;
import java.util.List;

public class FragmentHome extends Fragment {
    private RecyclerView rvLayanan, rvPesanan;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        rvLayanan = view.findViewById(R.id.rv_layanan);
        rvPesanan = view.findViewById(R.id.rv_pesanan_terbaru);

        setupLayanan();
        setupPesanan();

        return view;
    }

    private void setupLayanan() {
        List<LayananModel> listLayanan = new ArrayList<>();
        listLayanan.add(new LayananModel("Cuci Kering", 7000, "Kg", R.drawable.baju));
        listLayanan.add(new LayananModel("Cuci + Setrika", 10000, "Kg", R.drawable.iron));
        listLayanan.add(new LayananModel("Cuci Sepatu", 35000, "Pasang", R.drawable.shoe));
        listLayanan.add(new LayananModel("Cuci Selimut", 20000, "Lembar", R.drawable.blanket));

        rvLayanan.setLayoutManager(new GridLayoutManager(getContext(), 2));
        rvLayanan.setAdapter(new AdapterLayanan(listLayanan));
    }

    private void setupPesanan() {
        rvPesanan.setLayoutManager(new LinearLayoutManager(getContext()));
        rvPesanan.setAdapter(new AdapterPesanan());
    }
}