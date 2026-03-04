package co.edu.unipiloto.constraintlayout;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class EsquinaAbajoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_esquinaabajo);

        Button btnBack = findViewById(R.id.button_back);
        btnBack.setOnClickListener(v -> finish());

    }
}