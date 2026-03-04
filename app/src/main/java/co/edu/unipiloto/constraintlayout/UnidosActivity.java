package co.edu.unipiloto.constraintlayout;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class UnidosActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_unidos);

        Button btnBack = findViewById(R.id.button4);

        btnBack.setOnClickListener(v -> finish());
    }
}