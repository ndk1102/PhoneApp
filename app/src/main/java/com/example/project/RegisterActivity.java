package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        ImageView btnBack = findViewById(R.id.btnBack);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvGoToLogin = findViewById(R.id.txtGoToLogin);

        btnBack.setOnClickListener(v -> finish());

        btnRegister.setOnClickListener(v ->
                Toast.makeText(this, "Chức năng đăng ký đang phát triển", Toast.LENGTH_SHORT).show()
        );

        tvGoToLogin.setOnClickListener(v -> {
            finish();
        });
    }
}