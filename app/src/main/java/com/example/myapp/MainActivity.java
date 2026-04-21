package com.example.myapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.RetryPolicy;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.myapp.activities.LoginActivity;
import com.example.myapp.model.ApiStatus;
import com.example.myapp.model.User;
import com.example.myapp.model.UserRole;
import com.example.myapp.network.ApiClient;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatDelegate;
public class MainActivity extends AppCompatActivity {

    TextView textView;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        progressBar = findViewById(R.id.progressBar);

        EditText name, email, password;
        Button registerBtn,loginBtn;
        TextView result;
        RadioButton adminRadio, userRadio;

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        adminRadio = findViewById(R.id.adminRadio);
        userRadio = findViewById(R.id.userRadio);
        registerBtn = findViewById(R.id.registerBtn);
        loginBtn = findViewById(R.id.loginBtn);
        result = findViewById(R.id.result);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ✅ API CALL YAHI HOGA register
        registerBtn.setOnClickListener(v -> {

            progressBar.setVisibility(View.VISIBLE);

            String userName = name.getText().toString();
            String userEmail = email.getText().toString();
            String userPassword = password.getText().toString();

            if (userName.isEmpty() || userEmail.isEmpty() || userPassword.isEmpty()) {
                progressBar.setVisibility(View.GONE);
                result.setText("All fields required!");
                return;
            }

            UserRole role = UserRole.USER;
            if(adminRadio.isChecked()){
                role = UserRole.ADMIN;
            }

            User user = new User(userName, userEmail, userPassword, role);

            ApiClient.register(this, user, (status, message) -> {

                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if(getCurrentFocus() != null) {
                    imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                }
                progressBar.setVisibility(View.GONE);

                if(status == ApiStatus.SUCCESS){
//                    result.setText(message);
                    Snackbar.make(findViewById(android.R.id.content), message, Snackbar.LENGTH_LONG).show();
                } else {
//                    result.setText("Error: " + message);
                    Snackbar.make(findViewById(android.R.id.content), message, Snackbar.LENGTH_LONG).show();
                }
            });

        });


        // ✅ LOGIN BUTTON (IMPORTANT FIX)
        loginBtn.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
        });

    }
}

//CMD me likho:
//ipconfig
//jb hang ho or vh run n ho bs load ho tb use kre
//emulator.exe
//qemu-system-x86_64.exe