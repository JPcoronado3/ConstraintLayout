package co.edu.unipiloto.constraintlayout;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        Button btnEsquina = findViewById(R.id.button5);
        Button btnGrande = findViewById(R.id.button6);
        Button btnUnidos = findViewById(R.id.button7);
        Button btnEmail = findViewById(R.id.button8);
        Button btnFormulario = findViewById(R.id.button9);


        btnEsquina.setOnClickListener(v -> startActivity(new Intent(this, EsquinaAbajoActivity.class)));
        btnGrande.setOnClickListener(v -> startActivity(new Intent(this, GrandeActivity.class)));
        btnUnidos.setOnClickListener(v -> startActivity(new Intent(this, UnidosActivity.class)));
        btnEmail.setOnClickListener(v -> startActivity(new Intent(this, EmailActivity.class)));
        btnFormulario.setOnClickListener(v -> startActivity(new Intent(this, FormularioActivity.class)));

    }
}