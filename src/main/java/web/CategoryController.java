package web;

import entities.Category;
import metier.CategoryDaoImpl;  
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryDaoImpl categoryDao;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categoryDao.findAll());
        return "categories/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("category", new Category());
        return "categories/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Category category) {
        categoryDao.create(category);
        return "redirect:/categories";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) {
        Category cat = categoryDao.findById(id);
        if (cat == null) return "redirect:/categories";
        model.addAttribute("category", cat);
        return "categories/form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Category category) {
        categoryDao.update(category);
        return "redirect:/categories";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        Category cat = categoryDao.findById(id);
        if (cat != null) categoryDao.delete(cat);
        return "redirect:/categories";
    }
}
