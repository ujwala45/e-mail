package com.example.program12;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText to, sub, msg;
    Button send;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        to = findViewById(R.id.to);
        sub = findViewById(R.id.sub);
        msg = findViewById(R.id.msg);
        send = findViewById(R.id.send);

        send.setOnClickListener(v -> {

            String email = to.getText().toString().trim();
            String subject = sub.getText().toString().trim();
            String message = msg.getText().toString().trim();

            // Validation
            if (email.isEmpty() || subject.isEmpty() || message.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            }

            else if (email.length() < 8 || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Enter valid Email", Toast.LENGTH_SHORT).show();
            }

            else {
                Intent i = new Intent(Intent.ACTION_SEND);
                i.setType("message/rfc822");

                i.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
                i.putExtra(Intent.EXTRA_SUBJECT, subject);
                i.putExtra(Intent.EXTRA_TEXT, message);

                startActivity(Intent.createChooser(i, "Send Email"));

                Toast.makeText(this, "Email Sent", Toast.LENGTH_SHORT).show();
            }
        });
    }
}