package com.example.iotmonitor;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Étape 4 : déclaration des composants
    TextView tvTitle, tvStatus, tvTemperature, tvHumidity, tvLedStatus, tvAlert;
    EditText etThreshold;
    Switch switchLed;
    Button btnSimulate, btnReset;
    ImageView ivStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Étape 4 : liaison XML <-> Java
        tvTitle = findViewById(R.id.tvTitle);
        tvStatus = findViewById(R.id.tvStatus);
        tvTemperature = findViewById(R.id.tvTemperature);
        tvHumidity = findViewById(R.id.tvHumidity);
        tvLedStatus = findViewById(R.id.tvLedStatus);
        tvAlert = findViewById(R.id.tvAlert);
        etThreshold = findViewById(R.id.etThreshold);
        switchLed = findViewById(R.id.switchLed);
        btnSimulate = findViewById(R.id.btnSimulate);
        btnReset = findViewById(R.id.btnReset);
        ivStatus = findViewById(R.id.ivStatus);

        // Étapes 5 et 6 : mesure simulée + alerte
        btnSimulate.setOnClickListener(v -> {
            Random random = new Random();
            double temperature = 20 + random.nextDouble() * 15;
            int humidite = 30 + random.nextInt(51);

            tvTemperature.setText(
                    String.format(Locale.FRANCE, "Température : %.1f °C", temperature));
            tvHumidity.setText("Humidité : " + humidite + " %");

            String heure = new SimpleDateFormat("HH:mm:ss", Locale.FRANCE)
                    .format(new Date());
            tvStatus.setText("État : mesure simulée (" + heure + ")");
            ivStatus.setImageResource(android.R.drawable.presence_online);

            // Étape 6 : seuil
            String seuilTexte = etThreshold.getText().toString().trim();
            if (seuilTexte.isEmpty()) {
                tvAlert.setText("Seuil invalide");
                tvAlert.setTextColor(Color.parseColor("#FF9800"));
            } else {
                try {
                    double seuil = Double.parseDouble(seuilTexte);
                    if (temperature >= seuil) {
                        tvAlert.setText("Alerte : température élevée");
                        tvAlert.setTextColor(Color.RED);
                    } else {
                        tvAlert.setText("Température normale");
                        tvAlert.setTextColor(Color.parseColor("#4CAF50"));
                    }
                } catch (NumberFormatException e) {
                    tvAlert.setText("Seuil invalide");
                    tvAlert.setTextColor(Color.parseColor("#FF9800"));
                }
            }
            Log.d("IoTMonitor", "Mesure : " + temperature + " °C, " + humidite + " %");
        });

        // Étape 7 : LED
        switchLed.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                tvLedStatus.setText("LED : ON");
                tvLedStatus.setTextColor(Color.parseColor("#4CAF50"));
                Log.d("IoTMonitor", "LED activée");
            } else {
                tvLedStatus.setText("LED : OFF");
                tvLedStatus.setTextColor(Color.GRAY);
                Log.d("IoTMonitor", "LED désactivée");
            }
        });

        // Étape 8 : réinitialisation
        btnReset.setOnClickListener(v -> {
            tvTemperature.setText("Température : -- °C");
            tvHumidity.setText("Humidité : -- %");
            tvStatus.setText("État : non connecté");
            tvAlert.setText("Alerte : aucune");
            tvAlert.setTextColor(Color.BLACK);
            switchLed.setChecked(false);
            etThreshold.setText("");
            ivStatus.setImageResource(android.R.drawable.presence_offline);
            Log.d("IoTMonitor", "Interface réinitialisée");
        });
    }
}