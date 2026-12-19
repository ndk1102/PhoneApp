package com.example.project;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        UiUtils.applyInsets(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvGoToLogin = findViewById(R.id.txtGoToLogin);
        EditText editName = findViewById(R.id.editFullName);
        EditText editEmail = findViewById(R.id.editEmail);
        EditText editPassword = findViewById(R.id.editPassword);
        EditText editConfirm = findViewById(R.id.editConfirmPassword);

        btnBack.setOnClickListener(v -> finish());
        tvGoToLogin.setOnClickListener(v -> finish());

        btnRegister.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String email = editEmail.getText().toString().trim();
            String pw = editPassword.getText().toString();
            String confirm = editConfirm.getText().toString();

            if (name.isEmpty()) { editName.setError("Vui lòng nhập họ tên"); return; }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                editEmail.setError("Email không hợp lệ"); return;
            }
            if (pw.length() < 6) { editPassword.setError("Mật khẩu tối thiểu 6 ký tự"); return; }
            if (!pw.equals(confirm)) { editConfirm.setError("Mật khẩu xác nhận không khớp"); return; }

            if (!AuthStore.register(this, name, email, pw)) {
                editEmail.setError("Email đã được đăng ký");
                return;
            }
            Toast.makeText(this, "Đăng ký thành công, hãy đăng nhập", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
