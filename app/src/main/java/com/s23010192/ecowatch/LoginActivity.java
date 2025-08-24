package com.s23010192.ecowatch;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;
    TextView tvBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvBack = findViewById(R.id.tvBack);

        btnLogin.setOnClickListener(v ->
                Toast.makeText(LoginActivity.this, "Login Clicked", Toast.LENGTH_SHORT).show()
        );

        tvBack.setOnClickListener(v -> finish());
    }
}
