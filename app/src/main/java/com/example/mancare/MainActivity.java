package com.example.mancare;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText usernameEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private Button registerButton;
    private SQLiteOpenHelper dbHelper;
    public static String currentUsername; // Stocăm numele utilizatorului conectat

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Wonderful Flavours"); // Setăm titlul aplicației
        setContentView(R.layout.activity_main);

        ImageView logoImageView = findViewById(R.id.logoImageView); // Adăugăm imaginea logo-ului
        usernameEditText = findViewById(R.id.editTextUsername);
        passwordEditText = findViewById(R.id.editTextPassword);
        loginButton = findViewById(R.id.buttonLogin);
        registerButton = findViewById(R.id.buttonRegister);

        dbHelper = new DatabaseHelper(this);

        loginButton.setOnClickListener(v -> {
            String username = usernameEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            SQLiteDatabase db = dbHelper.getReadableDatabase();
            boolean isValid = DatabaseHelper.validateUser(db, username, password);

            if (isValid) {
                Toast.makeText(MainActivity.this, "Logare reușită!", Toast.LENGTH_SHORT).show();
                currentUsername = username; // Salvează numele utilizatorului conectat
                Intent intent = new Intent(MainActivity.this, RecipesActivity.class);
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "Utilizator sau parolă incorectă!", Toast.LENGTH_SHORT).show();
            }
        });

        registerButton.setOnClickListener(v -> {
            String username = usernameEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            boolean isRegistered = DatabaseHelper.registerUser(db, username, password);

            if (isRegistered) {
                Toast.makeText(MainActivity.this, "Cont creat cu succes!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "Nume de utilizator deja existent!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}