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
@DisplayName("Tests d'intégration — ProductDaoImpl")
class ProductDaoImplTest {

    @Autowired
    private ProductDaoImpl productDao;

    @Autowired
    private CategoryDaoImpl categoryDao;

    private Category electronique;
    private Product  laptop;

    @BeforeEach
    void setUp() {
        electronique = new Category("Électronique", "Appareils électroniques");
        categoryDao.create(electronique);

        laptop = new Product("Laptop", 9000.0, electronique);
        productDao.create(laptop);
    }

    // ═══════════════════════════════════════════════
    //  CREATE
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("create() doit générer un ID automatique")
    void testCreate_idGenere() {
        Product p = new Product("Tablette", 3000.0);
        productDao.create(p);
        assertTrue(p.getId() > 0, "L'ID doit être > 0 après la sauvegarde");
    }

    @Test
    @DisplayName("create() avec catégorie : la FK doit être enregistrée")
    void testCreate_avecCategorie() {
        Product p = new Product("Souris", 250.0, electronique);
        productDao.create(p);

        Product retrouve = productDao.findById(p.getId());
        assertNotNull(retrouve.getCategory());
        assertEquals("Électronique", retrouve.getCategory().getName());
    }

    // ═══════════════════════════════════════════════
    //  FIND BY ID
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("findById() doit retourner le bon produit")
    void testFindById_trouve() {
        Product trouve = productDao.findById(laptop.getId());
        assertNotNull(trouve);
        assertEquals("Laptop", trouve.getName());
        assertEquals(9000.0, trouve.getPrice(), 0.001);
    }

    @Test
    @DisplayName("findById() doit retourner null si ID inexistant")
    void testFindById_introuvable() {
        assertNull(productDao.findById(99999));
    }

    // ═══════════════════════════════════════════════
    //  FIND ALL
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("findAll() doit retourner tous les produits persistés")
    void testFindAll() {
        productDao.create(new Product("Clavier", 400.0));
        productDao.create(new Product("Écran",   1800.0));

        List<Product> liste = productDao.findAll();
        // setUp a déjà créé 1 produit → 3 au total
        assertTrue(liste.size() >= 3);
    }

    @Test
    @DisplayName("findAll() doit retourner une liste vide si aucun produit")
    void testFindAll_vide() {
        productDao.delete(laptop);
        assertTrue(productDao.findAll().isEmpty());
    }

    // ═══════════════════════════════════════════════
    //  UPDATE
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("update() doit modifier le nom et le prix")
    void testUpdate() {
        laptop.setName("Laptop Pro");
        laptop.setPrice(11000.0);
        productDao.update(laptop);

        Product modifie = productDao.findById(laptop.getId());
        assertEquals("Laptop Pro", modifie.getName());
        assertEquals(11000.0, modifie.getPrice(), 0.001);
    }

    // ═══════════════════════════════════════════════
    //  DELETE
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("delete() doit supprimer le produit de la base")
    void testDelete() {
        int id = laptop.getId();
        productDao.delete(laptop);
        assertNull(productDao.findById(id), "Le produit ne doit plus exister");
    }

    // ═══════════════════════════════════════════════
    //  FIND BY CATEGORY (méthode ajoutée)
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("findByCategory() doit ne retourner que les produits de cette catégorie")
    void testFindByCategory() {
        Category mobilier = new Category("Mobilier", "Meubles de bureau");
        categoryDao.create(mobilier);
        productDao.create(new Product("Bureau", 1200.0, mobilier));

        List<Product> prodElec = productDao.findByCategory(electronique.getId());
        assertEquals(1, prodElec.size());
        assertEquals("Laptop", prodElec.get(0).getName());
    }
}
