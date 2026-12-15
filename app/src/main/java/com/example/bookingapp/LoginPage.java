package com.example.bookingapp;

import android.os.Bundle;
import android.content.Intent;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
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

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText emailInput = findViewById(R.id.inputemail);
        EditText passwordInput = findViewById(R.id.inputpassword);
        Button btnLogIn = findViewById(R.id.loginbut);

        btnLogIn.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter both email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // user authentication
            // UserApiConnection includes functions for accessing authentication API
            UserApiConnection api = new UserApiConnection(LoginPage.this);
            api.authenticate(email, password, new UserApiConnection.AuthCallback() {
                @Override
                public void onSuccess(UserDataModel user) {
                    UserSession.getInstance().setCurrentUser(user);
                    Toast.makeText(LoginPage.this, "Welcome " + user.getFirstname(), Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(LoginPage.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                }

                @Override
                public void onError(String errorMessage) {
                    Toast.makeText(LoginPage.this, errorMessage, Toast.LENGTH_SHORT).show();
                    Log.e("LoginPage", errorMessage);
                }
            });

        });

        // TODO: implement threading & loading screen
        //       loading spinner after button press
        //       disable button after it has been pressed
        //       perform API call on background thread
        //       when response returned (including fail) hide loading spinner, re-enable button again

    }
}

