package projet.fst.ma.app.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Gestionnaire de base de données SQLite.
 * Gère la création et la mise à jour du schéma.
 */
public class MySQLiteHelper extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "ecole";

    // Script SQL de création de la table
    private static final String CREATE_TABLE_ETUDIANT =
            "create table etudiant(" +
                    "id INTEGER primary key autoincrement," +
                    "nom TEXT," +
                    "prenom TEXT)";

    public MySQLiteHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Exécution du script de création au premier lancement
        db.execSQL(CREATE_TABLE_ETUDIANT);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // En cas de changement de version, on supprime et on recrée
        db.execSQL("DROP table if exists etudiant");
        this.onCreate(db);
    }
}
