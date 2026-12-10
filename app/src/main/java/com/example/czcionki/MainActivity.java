package com.example.czcionki;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int indeks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        int margines = (int) (20 * getResources().getDisplayMetrics().density);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(margines + systemBars.left, margines + systemBars.top,
                    margines + systemBars.right, margines + systemBars.bottom);
            return insets;
        });

        TextView napisRozmiar = findViewById(R.id.napisRozmiar);
        TextView napisCytatu = findViewById(R.id.napisCytatu);
        SeekBar suwak = findViewById(R.id.suwakRozmiaru);
        Button przycisk = findViewById(R.id.przyciskDalej);

        String[] napisy = {"Dzień dobry", "Good morning", "Buenos dias"};

        suwak.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                napisRozmiar.setText("Rozmiar: " + progress);
                napisCytatu.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        przycisk.setOnClickListener(view -> {
            indeks = (indeks + 1) % napisy.length;
            napisCytatu.setText(napisy[indeks]);
        });
    }
}
