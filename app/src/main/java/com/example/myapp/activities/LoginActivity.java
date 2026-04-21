package com.example.myapp.activities;

import android.content.Context;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapp.R;
import com.example.myapp.model.ApiStatus;
import com.example.myapp.model.User;
import com.example.myapp.model.UserRole;
import com.example.myapp.network.ApiClient;
import com.example.myapp.utils.ApiCallback;
import com.google.android.material.snackbar.Snackbar;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button loginBtn;
    TextView result;
    ProgressBar progressBar;
    RadioButton adminRadio, userRadio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        adminRadio = findViewById(R.id.adminRadio);
        userRadio = findViewById(R.id.userRadio);
        loginBtn = findViewById(R.id.loginBtn);
        result = findViewById(R.id.result);
        progressBar = findViewById(R.id.progressBar);


        loginBtn.setOnClickListener(v -> {

            progressBar.setVisibility(View.VISIBLE);

            String userEmail = email.getText().toString();
            String userPassword = password.getText().toString();

            if (userEmail.isEmpty() || userPassword.isEmpty()) {
                progressBar.setVisibility(View.GONE);
                result.setText("All fields required!");
                return;
            }

//            User user = new User("", userEmail, userPassword, UserRole.USER);
            UserRole role = UserRole.USER;

//            if(adminRadio.isChecked()){
//                role = UserRole.ADMIN;
//            }
            if(adminRadio.isChecked()){
                Toast.makeText(this, "ADMIN selected", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "USER selected", Toast.LENGTH_SHORT).show();
            }

            User user = new User("", userEmail, userPassword, role);

            progressBar.setVisibility(View.VISIBLE);

            ApiClient.login(this, user, (status, message) -> {

                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if(getCurrentFocus() != null) {
                    imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                }
                progressBar.setVisibility(View.GONE); // 👈 MUST

                if(status == ApiStatus.SUCCESS){
                    Snackbar.make(findViewById(android.R.id.content), message, Snackbar.LENGTH_LONG).show();
                } else {
                    Snackbar.make(findViewById(android.R.id.content), message, Snackbar.LENGTH_LONG).show();
                }
            });
        });
    }
}