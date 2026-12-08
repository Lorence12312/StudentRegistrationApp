package com.legaspi.studentregistrationapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextInputEditText edtFirstName = findViewById(R.id.textFieldEditText);
        TextInputEditText edtLastName = findViewById(R.id.textFieldEditTexts);
        TextInputEditText edtAddress = findViewById(R.id.etAddress);
        TextInputEditText edtEmail = findViewById(R.id.etEmail);
        TextInputEditText edtContact = findViewById(R.id.etContact);
        TextInputEditText edtPassword = findViewById(R.id.etPassword);
        TextInputEditText edtConfirmPassword = findViewById(R.id.etConfirmPassword);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String firstName = edtFirstName.getText() != null ? edtFirstName.getText().toString().trim() : "";
            String lastName = edtLastName.getText() != null ? edtLastName.getText().toString().trim() : "";
            String name = (firstName + " " + lastName).trim();
            String address = edtAddress.getText() != null ? edtAddress.getText().toString().trim() : "";
            String email = edtEmail.getText() != null ? edtEmail.getText().toString().trim() : "";
            String contact = edtContact.getText() != null ? edtContact.getText().toString().trim() : "";
            String password = edtPassword.getText() != null ? edtPassword.getText().toString() : "";
            String confirm = edtConfirmPassword.getText() != null ? edtConfirmPassword.getText().toString() : "";

            if (name.isEmpty() || address.isEmpty() ||
                    !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ||
                    !contact.matches("09[0-9]{9}") ||
                    password.length() < 6 ||
                    !password.equals(confirm)) {
                Toast.makeText(this, "Check all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Bundle b = new Bundle();
            b.putString("name", name);
            b.putString("address", address);
            b.putString("email", email);
            b.putString("contact", contact);

            Intent i = new Intent(this, ProfileActivity.class);
            i.putExtras(b);
            startActivity(i);
        });
    }
}