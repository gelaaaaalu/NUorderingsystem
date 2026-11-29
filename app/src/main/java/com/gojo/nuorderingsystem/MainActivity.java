package com.gojo.nuorderingsystem;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Sample (demo) login credentials
    private static final String VALID_USERNAME = "student";
    private static final String VALID_PASSWORD = "nu12345";

    private EditText etUsername;
    private EditText etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect the Java variables to the XML components
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // What happens when LOGIN is tapped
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
                            Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this,
                            "Invalid username or password. Please try again.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
