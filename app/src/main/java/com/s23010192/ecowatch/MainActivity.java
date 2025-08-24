package com.s23010192.ecowatch;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnLogin, btnSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnLogin = findViewById(R.id.btnLogin);
        btnSignup = findViewById(R.id.btnSignup);

        btnLogin.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Login Clicked", Toast.LENGTH_SHORT).show()
        );

        btnSignup.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Sign Up Clicked", Toast.LENGTH_SHORT).show()
        );
    }
}