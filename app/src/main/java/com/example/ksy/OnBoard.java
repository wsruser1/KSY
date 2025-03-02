package com.example.ksy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class OnBoard extends AppCompatActivity {
    private ImageView acaunt, chat, home, frends, setting;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_on_board);

        home = (ImageView)findViewById(R.id.imageView68);
        setting = (ImageView)findViewById(R.id.imageView69);
        acaunt = (ImageView)findViewById(R.id.imageView71);
        chat = (ImageView)findViewById(R.id.imageView70);
        frends = (ImageView)findViewById(R.id.imageView72);


        imageClick();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void imageClick () {
        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OnBoard.this, Home.class);
                startActivity(intent);
            }
        });
        setting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OnBoard.this, Setting.class);
                startActivity(intent);
            }
        });
        chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OnBoard.this, Cart.class);
                startActivity(intent);
            }
        });
        acaunt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OnBoard.this, Acaunt.class);
                startActivity(intent);
            }
        });
        frends.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OnBoard.this, Drug.class);
                startActivity(intent);
            }
        });
    }
    public void start(View v){
        Intent intent = new Intent(OnBoard.this, OnBoard3.class);
        startActivity(intent);
    }
}