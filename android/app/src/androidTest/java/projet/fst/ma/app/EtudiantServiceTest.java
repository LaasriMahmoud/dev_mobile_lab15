package projet.fst.ma.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import android.content.Context;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.List;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.service.EtudiantService;

/**
 * Tests d'intégration pour le service EtudiantService utilisant SQLite.
 * Ces tests s'exécutent sur un environnement Android (émulateur ou réel).
 */
@RunWith(AndroidJUnit4.class)
public class EtudiantServiceTest {

    private EtudiantService etudiantService;

    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        etudiantService = new EtudiantService(context);
        
        // Nettoyage de la base avant chaque test pour avoir un environnement prévisible
        for (Etudiant e : etudiantService.findAll()) {
            etudiantService.delete(e);
        }
    }

    @Test
    public void testCreateAndFindAll() {
        // 1. Création
        Etudiant e1 = new Etudiant("ALAMI", "Ali");
        etudiantService.create(e1);
        
        // 2. Vérification
        List<Etudiant> list = etudiantService.findAll();
        assertEquals(1, list.size());
        assertEquals("ALAMI", list.get(0).getNom());
    }

    @Test
    public void testFindById() {
        etudiantService.create(new Etudiant("BENANI", "Sami"));
        List<Etudiant> list = etudiantService.findAll();
        int id = list.get(0).getId();
        
        Etudiant found = etudiantService.findById(id);
        assertNotNull(found);
        assertEquals("BENANI", found.getNom());
    }

    @Test
    public void testDelete() {
        etudiantService.create(new Etudiant("TEST", "To Delete"));
        List<Etudiant> list = etudiantService.findAll();
        Etudiant e = list.get(0);
        
        etudiantService.delete(e);
        
        Etudiant found = etudiantService.findById(e.getId());
        assertNull(found);
    }
}
