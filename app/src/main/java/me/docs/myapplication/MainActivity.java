package me.docs.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button bg1,bg2;
    Gracz g1,g2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bg1 = findViewById(R.id.button);
        bg2 = findViewById(R.id.button2);
        g1 = new Gracz(true,bg1);
        g2 = new Gracz(false,bg2);
        bg1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                g1.odwrocAktywnosc();
                g2.odwrocAktywnosc();
            }
        });
        bg2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                g1.odwrocAktywnosc();
                g2.odwrocAktywnosc();
            }
        });
    }
}