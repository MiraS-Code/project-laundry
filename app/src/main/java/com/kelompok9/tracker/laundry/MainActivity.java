package com.kelompok9.tracker.laundry;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.kelompok9.tracker.laundry.ui.FragmentHome;
import com.kelompok9.tracker.laundry.ui.FragmentPesanan;
import com.kelompok9.tracker.laundry.ui.FragmentProfil;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new FragmentHome())
                    .commit();
        }

        bottomNav.setOnNavigationItemSelectedListener(item -> {
            Fragment selectedFragment = null;


            if (item.getItemId() == R.id.nav_home) {
                selectedFragment = new FragmentHome();
            } else if (item.getItemId() == R.id.nav_pesanan) {
                selectedFragment = new FragmentPesanan();
            } else if (item.getItemId() == R.id.nav_profil) {
                selectedFragment = new FragmentProfil();
            }


            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }

            return true;
        });
    }
}