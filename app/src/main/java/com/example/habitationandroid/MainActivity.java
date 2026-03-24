package com.example.habitationandroid; // Vérifie bien que c'est TON nom de package

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast; // Pour afficher un petit message d'erreur
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Déclaration des éléments de l'interface
    private EditText surfaceInput, piecesInput;
    private CheckBox piscineCheckbox;
    private TextView resultView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Lie le XML au code

        // Liaison XML <-> Java
        surfaceInput = findViewById(R.id.input_surface);
        piecesInput = findViewById(R.id.input_pieces);
        piscineCheckbox = findViewById(R.id.checkbox_piscine);
        resultView = findViewById(R.id.result);

        // Écouteur du bouton "Calculer"
        findViewById(R.id.button_calcul).setOnClickListener(v -> calculer());
    }

    private void calculer() {
        // 1. On récupère le texte sous forme de String
        String s = surfaceInput.getText().toString();
        String p = piecesInput.getText().toString();

        // 2. Sécurité : On vérifie si les champs sont vides avant de convertir
        if (s.isEmpty() || p.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return; // On arrête la fonction ici pour ne pas faire planter l'app
        }

        try {
            // 3. Conversion du texte en nombres
            double surface = Double.parseDouble(s);
            int pieces = Integer.parseInt(p);
            boolean piscine = piscineCheckbox.isChecked();

            // 4. Calcul des impôts
            double impotBase = surface * 2;
            double supplement = (pieces * 50) + (piscine ? 100 : 0);
            double total = impotBase + supplement;

            // 5. Affichage du résultat
            resultView.setText("Impôt total : " + total + " DH");

        } catch (NumberFormatException e) {
            // Au cas où l'utilisateur arrive à taper autre chose que des chiffres
            resultView.setText("Erreur : Saisie invalide");
        }
    }
}