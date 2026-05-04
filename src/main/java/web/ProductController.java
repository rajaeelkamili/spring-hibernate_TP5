package web;

import dao.IDao;
import entities.Category;
import entities.Product;
import metier.ProductDaoImpl;
import metier.CategoryDaoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductDaoImpl productDao;

    @Autowired
    private CategoryDaoImpl categoryDao;
    
    // ── GET /products ─────────────────────────────────────────────
    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productDao.findAll());
        return "products/list";
    }

    // ── GET /products/{id} ────────────────────────────────────────
    @GetMapping("/{id}")
    public String detail(@PathVariable int id, Model model) {
        Product p = productDao.findById(id);
        if (p == null) return "redirect:/products";
        model.addAttribute("product", p);
        return "products/detail";
    }

    // ── GET /products/new ─────────────────────────────────────────
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryDao.findAll());
        return "products/form";
    }

    // ── POST /products/save ───────────────────────────────────────
    @PostMapping("/save")
    public String save(@ModelAttribute Product product,
                       @RequestParam(required = false) Integer categoryId) {
        if (categoryId != null) {
            product.setCategory(categoryDao.findById(categoryId));
        }
        productDao.create(product);
        return "redirect:/products";
    }

    // ── GET /products/{id}/edit ───────────────────────────────────
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) {
        Product p = productDao.findById(id);
        if (p == null) return "redirect:/products";
        model.addAttribute("product", p);
        model.addAttribute("categories", categoryDao.findAll());
        return "products/form";
    }

    // ── POST /products/update ─────────────────────────────────────
    @PostMapping("/update")
    public String update(@ModelAttribute Product product,
                         @RequestParam(required = false) Integer categoryId) {
        if (categoryId != null) {
            product.setCategory(categoryDao.findById(categoryId));
        }
        productDao.update(product);
        return "redirect:/products";
    }

    // ── GET /products/{id}/delete ─────────────────────────────────
    @GetMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        Product p = productDao.findById(id);
        if (p != null) productDao.delete(p);
        return "redirect:/products";
    }
}
