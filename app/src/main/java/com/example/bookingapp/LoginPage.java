package com.example.bookingapp;

import android.os.Bundle;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.loginpage);

        // window insets - stops app from covering android widgets e.g battery, time
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText emailInput = findViewById(R.id.inputemail);
        EditText passwordInput = findViewById(R.id.inputpassword);
        Button btnLogIn = findViewById(R.id.loginbut);
        ProgressBar progressBar = findViewById(R.id.progressBar);

        btnLogIn.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter both email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (progressBar != null) progressBar.setVisibility(View.VISIBLE);
            btnLogIn.setEnabled(false); // don't let user press login again while loading

            // user authentication
            // UserApiConnection includes functions for accessing authentication API
            UserApiConnection api = new UserApiConnection(LoginPage.this);
            api.authenticate(email, password, new UserApiConnection.AuthCallback() {
                @Override
                public void onSuccess(UserDataModel user) {
                    if (progressBar != null) progressBar.setVisibility(View.GONE);
                    UserSession.getInstance().setCurrentUser(user);

                    Toast.makeText(LoginPage.this, "Welcome " + user.getFirstname(), Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(LoginPage.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                }

                @Override
                public void onError(String errorMessage) {
                    if (progressBar != null) progressBar.setVisibility(View.GONE);
                    btnLogIn.setEnabled(true);

                    Toast.makeText(LoginPage.this, errorMessage, Toast.LENGTH_SHORT).show();
                    Log.e("LoginPage", errorMessage);
                }
            });

        });
    }
}

