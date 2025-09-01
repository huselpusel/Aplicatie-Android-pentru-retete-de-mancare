package com.example.mancare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {
    private RadioGroup question1Group, question2Group, question3Group;
    private EditText emailEditText;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Wonderful Flavours"); // Setăm titlul aplicației
        setContentView(R.layout.activity_quiz);

        question1Group = findViewById(R.id.question1Group);
        question2Group = findViewById(R.id.question2Group);
        question3Group = findViewById(R.id.question3Group);
        emailEditText = findViewById(R.id.emailEditText);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(v -> {
            int score = 0;

            int q1Selected = question1Group.getCheckedRadioButtonId();
            int q2Selected = question2Group.getCheckedRadioButtonId();
            int q3Selected = question3Group.getCheckedRadioButtonId();

            if (q1Selected == -1 || q2Selected == -1 || q3Selected == -1) {
                Toast.makeText(this, "Te rugăm să răspunzi la toate întrebările.", Toast.LENGTH_SHORT).show();
                return;
            }

            String q1Answer = (q1Selected == R.id.question1_correct) ? "Corect" : "Gresit";
            String q2Answer = (q2Selected == R.id.question2_correct) ? "Corect" : "Gresit";
            String q3Answer = (q3Selected == R.id.question3_correct) ? "Corect" : "Gresit";

            if (q1Selected == R.id.question1_correct) score++;
            if (q2Selected == R.id.question2_correct) score++;
            if (q3Selected == R.id.question3_correct) score++;

            String email = emailEditText.getText().toString();
            if (email.isEmpty()) {
                Toast.makeText(this, "Te rugăm să introduci un email.", Toast.LENGTH_SHORT).show();
                return;
            }

            String message = "Salut,\n\nNume utilizator: " + MainActivity.currentUsername + "\n\nRăspunsurile tale la quiz:\n" +
                    "Întrebarea 1: " +
                    "Răspuns ales: " + ((RadioButton) findViewById(q1Selected)).getText() + "\n" +
                    "Răspuns corect: 180°C\n" +
                    "Rezultat: " + q1Answer + "\n\n" +
                    "Întrebarea 2: " +
                    "Răspuns ales: " + ((RadioButton) findViewById(q2Selected)).getText() + "\n" +
                    "Răspuns corect: Făină de grâu dur\n" +
                    "Rezultat: " + q2Answer + "\n\n" +
                    "Întrebarea 3: " +
                    "Răspuns ales: " + ((RadioButton) findViewById(q3Selected)).getText() + "\n" +
                    "Răspuns corect: Busuioc\n" +
                    "Rezultat: " + q3Answer + "\n\n" +
                    "Scor total: " + score + "/3";

            Intent emailIntent = new Intent(Intent.ACTION_SEND);
            emailIntent.setType("text/plain");
            emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Rezultatele Quiz-ului");
            emailIntent.putExtra(Intent.EXTRA_TEXT, message);

            try {
                startActivity(Intent.createChooser(emailIntent, "Trimite email folosind:"));
            } catch (Exception e) {
                Toast.makeText(this, "Eroare la trimiterea email-ului.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
