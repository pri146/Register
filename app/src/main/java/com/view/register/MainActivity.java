package com.view.register;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText nameEdit, emailEdit, numberEdit, passEdit, confirmpassEdit, loginSwitch;
    Button btn1;


    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        nameEdit = findViewById(R.id.full_name);
        emailEdit = findViewById(R.id.email);
        numberEdit = findViewById(R.id.number);
        passEdit = findViewById(R.id.password);
        confirmpassEdit = findViewById(R.id.confirm_pass);
        loginSwitch = findViewById(R.id.loginSwitch);
        btn1 = findViewById(R.id.btn);

        loginSwitch.setOnClickListener(v->{
            Intent i = new Intent(this, loginActivity.class);
            startActivity(i);
        });
        btn1.setOnClickListener(v-> {
            String full_name = nameEdit.getText().toString().trim();
            String email = emailEdit.getText().toString().trim();
            String number = numberEdit.getText().toString().trim();
            String password = passEdit.getText().toString().trim();
            String confirm_pass = confirmpassEdit.getText().toString().trim();
            String login = loginSwitch.getText().toString().trim();


            Toast.makeText(this, "register successfully", Toast.LENGTH_SHORT).show();
        });

}
}

