package com.example.loginapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String user = etUsername.getText().toString();
            String pass = etPassword.getText().toString();

            if(user.equals("admin") && pass.equals("1234"))
            {
                Intent i = new Intent(LoginActivity.this, WelcomeActivity.class);
                i.putExtra("username", user);
                startActivity(i);
                finish();
            }
            else
            {
                Toast.makeText(this,"Invalid Credentials!",Toast.LENGTH_SHORT).show();
            }
        });

    }
}