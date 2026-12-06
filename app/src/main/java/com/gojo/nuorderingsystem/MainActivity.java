package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String VALID_USERNAME = "student";
    private static final String VALID_PASSWORD = "nu12345";

    private EditText etUsername;
    private EditText etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (username.isEmpty() && password.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter your username and password.",
                            Toast.LENGTH_SHORT).show();
                } else if (username.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter your username.",
                            Toast.LENGTH_SHORT).show();
                } else if (password.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter your password.",
                            Toast.LENGTH_SHORT).show();
                } else if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
                    Toast.makeText(MainActivity.this,
                            "Login successful! Welcome, " + username + ".",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
                    intent.putExtra("username", username);
                    startActivity(intent);

                } else {
                    Toast.makeText(MainActivity.this,
                            "Invalid username or password. Please try again.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}