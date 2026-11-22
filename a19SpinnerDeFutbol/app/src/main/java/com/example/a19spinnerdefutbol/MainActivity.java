package com.example.a19spinnerdefutbol;


import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    SpinnerAdapter adapter;
    TextView team;
    ImageView crest;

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

        spinner = findViewById(R.id.spinner);
        adapter = new SpinnerAdapter(this, TeamRepository.getTeams());
        spinner.setAdapter(adapter);
        team = findViewById(R.id.team);
        crest = findViewById(R.id.imageView);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Team seleccionado = (Team) parent.getItemAtPosition(position);
                // Aquí puedes manipular el elemento seleccionado como quieras
                //team = findViewById(R.id.team);
                //crest = findViewById(R.id.escudo);
                //seteear los datos
                team.setText(seleccionado.getName());
                crest.setImageResource(seleccionado.getCrest());
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });


    }
}