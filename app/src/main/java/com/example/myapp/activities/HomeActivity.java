package com.example.myapp.activities;

import static com.example.myapp.network.ApiClient.submitForm;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapp.R;
import com.example.myapp.model.ApiStatus;
import com.example.myapp.model.JobForm;
import com.example.myapp.network.ApiClient;

public class HomeActivity extends AppCompatActivity {

    ImageView whatsappBtn;
    EditText etName, etPhone, etEmail, etQualification, etPosition, etAddress;
    Button btnSubmit;
    Uri fileUri;
    Button btnUpload;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView aboutBtn = findViewById(R.id.aboutBtn);
        aboutBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AboutActivity.class);
            startActivity(intent);
        });

        whatsappBtn = findViewById(R.id.whatsappBtn);

        ImageView contactBtn = findViewById(R.id.contactBtn);

        contactBtn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:01206025035"));
            startActivity(intent);
        });

        whatsappBtn.setOnClickListener(v -> {

            String phone = "9310647920";
            String message = "Hello, I want job info";

            try {
                // WhatsApp open with message
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://wa.me/" + phone + "?text=" + Uri.encode(message)));
                startActivity(intent);

            } catch (Exception e) {
                // WhatsApp not installed → Play Store
                Intent playStore = new Intent(Intent.ACTION_VIEW);
                playStore.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.whatsapp"));
                startActivity(playStore);

                Toast.makeText(this, "Please install WhatsApp", Toast.LENGTH_SHORT).show();
            }
        });

        // Form fields
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etQualification = findViewById(R.id.etQualification);
        etPosition = findViewById(R.id.etPosition);
        etAddress = findViewById(R.id.etAddress);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnUpload = findViewById(R.id.btnUpload);

        btnUpload.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("*/*");
            startActivityForResult(intent, 1);
        });

        btnSubmit.setOnClickListener(v -> submitForm());
    }
        private void submitForm() {

            if(fileUri == null){
                Toast.makeText(this, "Please select resume", Toast.LENGTH_SHORT).show();
                return;
            }

            JobForm form = new JobForm();

            form.setName(etName.getText().toString().trim());
            form.setPhone(etPhone.getText().toString().trim());
            form.setEmail(etEmail.getText().toString().trim());
            form.setQualification(etQualification.getText().toString().trim());
            form.setPosition(etPosition.getText().toString().trim());
            form.setAddress(etAddress.getText().toString().trim());

            if(form.getName().isEmpty() || form.getPhone().isEmpty() || form.getEmail().isEmpty()){
                Toast.makeText(this, "Fill required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            ApiClient.submitForm(this, form, fileUri, (status, response) -> {
                if(status == ApiStatus.SUCCESS){
                    Toast.makeText(this, "Submitted Successfully", Toast.LENGTH_SHORT).show();

                    etName.setText("");
                    etPhone.setText("");
                    etEmail.setText("");
                    etQualification.setText("");
                    etPosition.setText("");
                    etAddress.setText("");

                } else {
                    Toast.makeText(this, "Error: " + response, Toast.LENGTH_LONG).show();
                }
            });

        }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK) {
            fileUri = data.getData();
            Toast.makeText(this, "File Selected", Toast.LENGTH_SHORT).show();
        }

    }
}