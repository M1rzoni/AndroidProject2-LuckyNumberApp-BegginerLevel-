package com.example.luckynumberapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {



    TextView luckyNumber;
    Button btnShareLuckyNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        luckyNumber = findViewById(R.id.tvLuckyNumber);
        btnShareLuckyNumber = findViewById(R.id.btnShareLuckyNumber);

        Intent intent = getIntent();
        String userName = intent.getStringExtra("name");



        btnShareLuckyNumber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareData(userName,generateRandomNumber());
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public int generateRandomNumber(){

        int randomNumber = (int) (Math.random()* 101);


        luckyNumber.setText(String.valueOf(randomNumber));

        return  randomNumber;

    }

    public void shareData(String username, int randomNumber){

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT,username + " got lucky today");
        intent.putExtra(Intent.EXTRA_TEXT, "HIS LUCKY NUMBER IS " + randomNumber);

        startActivity(Intent.createChooser(intent, "Choose a platform"));
    }

    @Override
    protected void onStart() {
        super.onStart();
        generateRandomNumber();
    }
}