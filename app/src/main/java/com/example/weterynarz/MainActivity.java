package com.example.weterynarz;

import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private EditText imieNazwiskoEditText;
    private ListView gatunekListView;
    private SeekBar wiekSeekBar;
    private TextView wiekTextView;
    private EditText celWizytyEditText;
    private EditText czasEditText;
    private String wybranyGatunek = "";
    private int wybranyWiek = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicjalizacja pól
        imieNazwiskoEditText = findViewById(R.id.editTextText);
        gatunekListView = findViewById(R.id.gatunekListView);
        wiekSeekBar = findViewById(R.id.seekBar3);
        wiekTextView = findViewById(R.id.textView7);
        celWizytyEditText = findViewById(R.id.editTextText5);
        czasEditText = findViewById(R.id.editTextTime);

        // Ustawienie listy gatunków
        String[] gatunki = {"Pies", "Kot", "Świnka morska"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, gatunki);
        gatunekListView.setAdapter(adapter);

        // Nasłuchiwanie wyboru gatunku
        gatunekListView.setOnItemClickListener((parent, view, position, id) -> {
            wybranyGatunek = gatunki[position];
            Toast.makeText(MainActivity.this, "Wybrany gatunek: " + wybranyGatunek, Toast.LENGTH_SHORT).show();
        });

        // Ustawienie suwaka wieku
        wiekSeekBar.setMax(20);
        wiekSeekBar.setProgress(7);
        wiekTextView.setText("7");
        wiekSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                wybranyWiek = progress;
                wiekTextView.setText(String.valueOf(wybranyWiek));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    public void confirmAppointment(View view) {
        String imieNazwisko = imieNazwiskoEditText.getText().toString().trim();
        String celWizyty = celWizytyEditText.getText().toString().trim();
        String czas = czasEditText.getText().toString().trim();

        // Walidacja
        if (imieNazwisko.isEmpty() || imieNazwisko.equals("Imie i nazwisko właściciela...")) {
            Toast.makeText(this, "Wpisz imię i nazwisko!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (wybranyGatunek.isEmpty()) {
            Toast.makeText(this, "Wybierz gatunek!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (celWizyty.isEmpty() || celWizyty.equals("Cel wizyty")) {
            Toast.makeText(this, "Wpisz cel wizyty!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (czas.isEmpty() || czas.equals("16:00")) {
            Toast.makeText(this, "Ustaw godzinę!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Tworzenie wiadomości potwierdzenia
        String wiadomosc = "Właściciel: " + imieNazwisko +
                "\nGatunek: " + wybranyGatunek +
                "\nWiek: " + wybranyWiek + " lat" +
                "\nCel wizyty: " + celWizyty +
                "\nGodzina: " + czas;

        // Wyświetlenie dialogu potwierdzenia
        new AlertDialog.Builder(this)
                .setTitle("Potwierdź wizytę")
                .setMessage(wiadomosc)
                .setPositiveButton("OK", (dialog, which) -> {
                    Toast.makeText(MainActivity.this, "Wizyta zatwierdzona!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Anuluj", null)
                .show();
    }
}