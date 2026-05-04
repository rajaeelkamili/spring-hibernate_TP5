package entities;

import javax.persistence.*;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private double price;

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    // Constructeur vide requis par JPA
    public Product() {}

    // Constructeur pratique
    public Product(String name, double price) {
        this.name  = name;
        this.price = price;
    }

    public Product(String name, double price, Category category) {
        this.name     = name;
        this.price    = price;
        this.category = category;
    }

    // --- Getters & Setters ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    @Override
    public String toString() {
        String cat = (category != null) ? category.getName() : "sans catégorie";
        return "Product{id=" + id + ", name='" + name + "', price=" + price
               + ", category='" + cat + "'}";
    }
}
