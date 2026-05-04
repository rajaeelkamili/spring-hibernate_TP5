package metier;

import entities.Category;
import entities.Product;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;
import util.TestConfig;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@SpringJUnitConfig(TestConfig.class)
@Transactional
@DisplayName("Tests d'intégration — CategoryDaoImpl")
class CategoryDaoImplTest {

    @Autowired private CategoryDaoImpl categoryDao;
    @Autowired private ProductDaoImpl  productDao;

    @Test
    @DisplayName("create() doit générer un ID")
    void testCreate() {
        Category cat = new Category("Informatique", "Matériel info");
        boolean ok = categoryDao.create(cat);
        assertTrue(ok);
        assertTrue(cat.getId() > 0);
    }

    @Test
    @DisplayName("findAll() doit retourner toutes les catégories créées")
    void testFindAll() {
        categoryDao.create(new Category("A", "desc A"));
        categoryDao.create(new Category("B", "desc B"));
        List<Category> liste = categoryDao.findAll();
        assertTrue(liste.size() >= 2);
    }

    @Test
    @DisplayName("findById() doit retourner la catégorie correcte")
    void testFindById() {
        Category cat = new Category("Téléphonie", "Smartphones");
        categoryDao.create(cat);

        Category trouve = categoryDao.findById(cat.getId());
        assertNotNull(trouve);
        assertEquals("Téléphonie", trouve.getName());
        assertEquals("Smartphones", trouve.getDescription());
    }

    @Test
    @DisplayName("update() doit modifier nom et description")
    void testUpdate() {
        Category cat = new Category("Ancien", "vieille desc");
        categoryDao.create(cat);

        cat.setName("Nouveau");
        cat.setDescription("nouvelle desc");
        categoryDao.update(cat);

        Category modifie = categoryDao.findById(cat.getId());
        assertEquals("Nouveau", modifie.getName());
    }

    @Test
    @DisplayName("delete() doit supprimer la catégorie")
    void testDelete() {
        Category cat = new Category("À supprimer", "");
        categoryDao.create(cat);
        int id = cat.getId();

        categoryDao.delete(cat);
        assertNull(categoryDao.findById(id));
    }

    @Test
    @DisplayName("La relation @ManyToOne doit être persistée dans la table product")
    void testRelationManyToOne() {
        Category reseau = new Category("Réseau", "Équipements réseau");
        categoryDao.create(reseau);

        Product switch24 = new Product("Switch 24 ports", 2400.0, reseau);
        productDao.create(switch24);

        // Recharger depuis la BDD et vérifier la FK
        Product retrouve = productDao.findById(switch24.getId());
        assertNotNull(retrouve.getCategory(), "La catégorie doit être chargée");
        assertEquals("Réseau", retrouve.getCategory().getName());
    }
}
