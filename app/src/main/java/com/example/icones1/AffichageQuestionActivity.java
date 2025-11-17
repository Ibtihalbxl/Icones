package com.example.icones1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class AffichageQuestionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.affichagequestionactivity);

        TextView question = findViewById(R.id.question);
        Button btnOui = findViewById(R.id.btnOui);
        Button btnNon = findViewById(R.id.btnNon);

        String appName = getIntent().getStringExtra("appName");
        String description = getIntent().getStringExtra("description");

        question.setText("Voulez-vous travailler avec " + appName + " qui est "  + description + " ?");
55
        btnOui.setOnClickListener(v -> {
            AlertDialog.Builder adb = new AlertDialog.Builder(AffichageQuestionActivity.this);
            adb.setTitle("Ton choix");
            adb.setMessage("Ton choix est \"" + appName + "\"");
            adb.setPositiveButton("Ok", (dialog, which) -> finish());
            adb.show();
        });

        btnNon.setOnClickListener(v -> finish());
    }
}
