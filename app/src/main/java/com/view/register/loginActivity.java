package com.view.register;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class loginActivity extends AppCompatActivity{
    EditText loginEdit, numemailEdit, logpassEdit, loginSwitch;

    Button btn2;

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        numemailEdit = findViewById(R.id.numberEmail);
        logpassEdit = findViewById(R.id.loginPassword);
        loginSwitch = findViewById(R.id.loginSwitch);
        btn2 = findViewById(R.id.loginBtn);

    }

}
