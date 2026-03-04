package co.edu.unipiloto.constraintlayout;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class FormularioActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);

        Button btnBack = findViewById(R.id.registrar);
        btnBack.setOnClickListener(v -> finish());
    }
}
