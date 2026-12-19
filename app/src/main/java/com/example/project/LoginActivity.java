package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        UiUtils.applyInsets(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView txtGoToRegister = findViewById(R.id.txtGoToRegister);
        TextView txtForgotPassword = findViewById(R.id.txtForgotPassword);
        EditText editEmail = findViewById(R.id.editEmail);
        EditText editPassword = findViewById(R.id.editPassword);

        btnBack.setOnClickListener(v -> finish());

        btnLogin.setOnClickListener(v -> {
            String email = editEmail.getText().toString().trim();
            String password = editPassword.getText().toString();

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                editEmail.setError("Email không hợp lệ");
                return;
            }
            if (password.isEmpty()) {
                editPassword.setError("Vui lòng nhập mật khẩu");
                return;
            }
            if (!AuthStore.login(this, email, password)) {
                Toast.makeText(this, "Sai email hoặc mật khẩu", Toast.LENGTH_SHORT).show();
                return;
            }
            finish(); // quay lại màn hình trước, MainActivity tự cập nhật thông tin tài khoản
        });

        txtGoToRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));

        txtForgotPassword.setOnClickListener(v -> showResetDialog(editEmail.getText().toString().trim()));
    }

    /** Đặt lại mật khẩu cục bộ (demo: chưa có server để gửi email xác minh). */
    private void showResetDialog(String prefillEmail) {
        android.widget.LinearLayout box = new android.widget.LinearLayout(this);
        box.setOrientation(android.widget.LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        box.setPadding(pad, pad / 2, pad, 0);

        EditText email = new EditText(this);
        email.setHint("Email đã đăng ký");
        email.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        email.setText(prefillEmail);
        EditText pw = new EditText(this);
        pw.setHint("Mật khẩu mới (tối thiểu 6 ký tự)");
        pw.setInputType(android.text.InputType.TYPE_CLASS_TEXT
                | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        box.addView(email);
        box.addView(pw);

        new AlertDialog.Builder(this)
                .setTitle("Quên mật khẩu")
                .setView(box)
                .setNegativeButton("Hủy", null)
                .setPositiveButton("Đặt lại", (d, w) -> {
                    String e = email.getText().toString().trim();
                    String p = pw.getText().toString();
                    if (p.length() < 6) {
                        Toast.makeText(this, "Mật khẩu tối thiểu 6 ký tự", Toast.LENGTH_SHORT).show();
                    } else if (AuthStore.resetPassword(this, e, p)) {
                        Toast.makeText(this, "Đã đặt lại mật khẩu", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Email chưa được đăng ký", Toast.LENGTH_SHORT).show();
                    }
                }).show();
    }
}
