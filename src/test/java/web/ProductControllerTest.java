package web;

import dao.IDao;
import entities.Category;
import entities.Product;
import metier.ProductDaoImpl;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
@DisplayName("Tests unitaires — ProductController")
class ProductControllerTest {

    @Mock private ProductDaoImpl    productDao;
    @Mock private IDao<Category>    categoryDao;
    @Mock private Model             model;

    @InjectMocks
    private ProductController controller;

    // ═══════════════════════════════════════════════
    //  GET /products — liste
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("list() doit appeler findAll() et retourner 'products/list'")
    void testList() {
        List<Product> produits = Arrays.asList(
                new Product("Produit A", 100.0),
                new Product("Produit B", 200.0));
        when(productDao.findAll()).thenReturn(produits);

        String vue = controller.list(model);

        assertEquals("products/list", vue);
        verify(model).addAttribute("products", produits);
        verify(productDao, times(1)).findAll();
    }

    @Test
    @DisplayName("list() doit fonctionner même si la liste est vide")
    void testList_vide() {
        when(productDao.findAll()).thenReturn(Collections.emptyList());

        String vue = controller.list(model);

        assertEquals("products/list", vue);
        verify(model).addAttribute(eq("products"), anyList());
    }

    // ═══════════════════════════════════════════════
    //  GET /products/{id} — détail
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("detail() doit retourner 'products/detail' si le produit existe")
    void testDetail_trouve() {
        Product p = new Product("Laptop", 9000.0);
        when(productDao.findById(1)).thenReturn(p);

        String vue = controller.detail(1, model);

        assertEquals("products/detail", vue);
        verify(model).addAttribute("product", p);
    }

    @Test
    @DisplayName("detail() doit rediriger si le produit est introuvable")
    void testDetail_introuvable() {
        when(productDao.findById(999)).thenReturn(null);

        String vue = controller.detail(999, model);

        assertEquals("redirect:/products", vue);
        verify(model, never()).addAttribute(eq("product"), any());
    }

    // ═══════════════════════════════════════════════
    //  GET /products/new — formulaire création
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("createForm() doit préparer un produit vide et la liste des catégories")
    void testCreateForm() {
        List<Category> cats = List.of(new Category("Électronique", ""));
        when(categoryDao.findAll()).thenReturn(cats);

        String vue = controller.createForm(model);

        assertEquals("products/form", vue);
        verify(model).addAttribute(eq("product"), any(Product.class));
        verify(model).addAttribute("categories", cats);
    }

    // ═══════════════════════════════════════════════
    //  POST /products/save
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("save() sans catégorie doit appeler create() et rediriger")
    void testSave_sansCategorie() {
        Product p = new Product("Nouveau", 500.0);
        when(productDao.create(p)).thenReturn(true);

        String vue = controller.save(p, null);

        assertEquals("redirect:/products", vue);
        verify(productDao).create(p);
        assertNull(p.getCategory(), "La catégorie doit rester null");
    }

    @Test
    @DisplayName("save() avec categoryId doit associer la catégorie au produit")
    void testSave_avecCategorie() {
        Category cat = new Category("Tech", "");
        Product  p   = new Product("Produit", 300.0);
        when(categoryDao.findById(5)).thenReturn(cat);

        controller.save(p, 5);

        assertEquals(cat, p.getCategory(), "La catégorie doit être assignée");
        verify(productDao).create(p);
    }

    // ═══════════════════════════════════════════════
    //  GET /products/{id}/delete
    // ═══════════════════════════════════════════════

    @Test
    @DisplayName("delete() doit appeler delete() sur le DAO puis rediriger")
    void testDelete() {
        Product p = new Product("À supprimer", 100.0);
        when(productDao.findById(3)).thenReturn(p);

        String vue = controller.delete(3);

        assertEquals("redirect:/products", vue);
        verify(productDao).delete(p);
    }

    @Test
    @DisplayName("delete() ne doit pas planter si le produit n'existe pas")
    void testDelete_introuvable() {
        when(productDao.findById(999)).thenReturn(null);

        String vue = controller.delete(999);

        assertEquals("redirect:/products", vue);
        verify(productDao, never()).delete(any());
    }
}
