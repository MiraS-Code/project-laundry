package com.kelompok9.tracker.laundry.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
// WAJIB: Pastikan import yang ini
import androidx.fragment.app.Fragment;

import com.kelompok9.tracker.laundry.R;

public class FragmentPesanan extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_pesanan, container, false);
    }
}