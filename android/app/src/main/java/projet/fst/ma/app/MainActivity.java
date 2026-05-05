package projet.fst.ma.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.service.EtudiantService;

/**
 * Activité principale gérant l'interface graphique de gestion des étudiants.
 */
public class MainActivity extends AppCompatActivity {

    private EditText nom;
    private EditText prenom;
    private Button add;

    private EditText id;
    private Button rechercher;
    private Button supprimer;
    private TextView res;

    /**
     * Vide les champs de saisie après une action.
     */
    void clear() {
        nom.setText("");
        prenom.setText("");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final EtudiantService es = new EtudiantService(this);

        // Initialisation des composants graphiques
        nom = (EditText) findViewById(R.id.nom);
        prenom = (EditText) findViewById(R.id.prenom);
        add = (Button) findViewById(R.id.bn);

        id = (EditText) findViewById(R.id.id);
        rechercher = (Button) findViewById(R.id.load);
        supprimer = (Button) findViewById(R.id.delete);
        res = (TextView) findViewById(R.id.res);

        // Action : Ajouter un étudiant
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String n = nom.getText().toString();
                String p = prenom.getText().toString();
                
                if(n.isEmpty() || p.isEmpty()){
                    Toast.makeText(MainActivity.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }

                es.create(new Etudiant(n, p));
                clear();

                // Log des étudiants pour vérification
                for (Etudiant e : es.findAll()) {
                    Log.d("Etudiant", e.getId() + " : " + e.getNom() + " " + e.getPrenom());
                }

                Toast.makeText(MainActivity.this, "Étudiant ajouté avec succès", Toast.LENGTH_SHORT).show();
            }
        });

        // Action : Rechercher un étudiant par ID
        rechercher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String txt = id.getText().toString().trim();
                if (txt.isEmpty()) {
                    res.setText("");
                    Toast.makeText(MainActivity.this, "Veuillez saisir un ID", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    Etudiant e = es.findById(Integer.parseInt(txt));
                    if (e == null) {
                        res.setText("");
                        Toast.makeText(MainActivity.this, "Étudiant introuvable", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    res.setText("Résultat : " + e.getNom() + " " + e.getPrenom());
                } catch (NumberFormatException ex) {
                    Toast.makeText(MainActivity.this, "ID invalide", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Action : Supprimer un étudiant par ID
        supprimer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String txt = id.getText().toString().trim();
                if (txt.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Veuillez saisir un ID", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    Etudiant e = es.findById(Integer.parseInt(txt));
                    if (e == null) {
                        Toast.makeText(MainActivity.this, "Aucun étudiant correspondant à cet ID", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    es.delete(e);
                    res.setText("");
                    Toast.makeText(MainActivity.this, "Étudiant supprimé", Toast.LENGTH_SHORT).show();
                } catch (NumberFormatException ex) {
                    Toast.makeText(MainActivity.this, "ID invalide", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
