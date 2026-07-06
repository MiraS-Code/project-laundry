package com.kelompok9.tracker.laundry.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.kelompok9.tracker.laundry.MainActivity;
import com.kelompok9.tracker.laundry.R;

public class ActivityLogin extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);

        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();


            if (!username.isEmpty() && !password.isEmpty()) {

                Intent intent = new Intent(ActivityLogin.this, MainActivity.class);
                startActivity(intent);


                finish();
            } else {
                Toast.makeText(ActivityLogin.this, "Username dan Password wajib diisi!", Toast.LENGTH_SHORT).show();
            }
        });

        Button btnDaftar = findViewById(R.id.btn_daftar);

        btnDaftar.setOnClickListener(v -> {

            Intent intent = new Intent(ActivityLogin.this, ActivityRegister.class);
            startActivity(intent);
        });
    }
}