package com.example.ksy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
//import com.google.firebase.firestore.auth.User;
import com.example.ksy.User;

public class LogIn extends AppCompatActivity {

    private EditText editTextName;
    private EditText editTextEmail;
    private Button buttonSend;
    private ImageView n;

    private DatabaseReference databaseReference;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_in);
        editTextName = findViewById(R.id.editTextText);
        editTextEmail = findViewById(R.id.editTextText2);
        buttonSend = findViewById(R.id.button);
        n = findViewById(R.id.imageView10);

        imageClick();
        databaseReference = FirebaseDatabase.getInstance().getReference("users");
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
            });
        buttonSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendUserData();
            }
        });
    }
    private void sendUserData() {
        String name = editTextName.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(LogIn.this, "Please enter name and email", Toast.LENGTH_SHORT).show();
            return;
        }
        String userId = databaseReference.push().getKey();
        User user = new User(name, email);
        databaseReference.child(userId).setValue(user);

        Toast.makeText(LogIn.this, "Data sent successfully", Toast.LENGTH_SHORT).show();
    }
    public void imageClick () {
        n.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LogIn.this, Code.class);
                startActivity(intent);
            }
        });
    }
}