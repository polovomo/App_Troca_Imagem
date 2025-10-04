package br.ulbra.app_trocaimg;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnFoto1, btnFoto2;
    ImageView imgPadrao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imgPadrao = findViewById(R.id.imgPadrao);
        btnFoto1  = findViewById(R.id.btnFoto1);
        btnFoto2  = findViewById(R.id.btnFoto2);

        btnFoto1.setOnClickListener(view -> {
            imgPadrao.setImageResource(R.drawable.perfil_de_usuario);
        });

        // Configurar clique do botão 2
        btnFoto2.setOnClickListener(view -> {
            imgPadrao.setImageResource(R.drawable.icone2);
        });




    }
}