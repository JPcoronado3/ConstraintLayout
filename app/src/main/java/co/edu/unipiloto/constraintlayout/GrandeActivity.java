package co.edu.unipiloto.constraintlayout;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class GrandeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grande);

        Button btnBack = findViewById(R.id.button3);

        btnBack.setOnClickListener(v -> finish());
    }
}
