package metier;

import dao.IDao;
import entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class ProductDaoImpl implements IDao<Product> {

    @Autowired
    private SessionFactory sessionFactory;

    private Session session() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public boolean create(Product product) {
        session().save(product);
        return true;
    }

    @Override
    public boolean delete(Product product) {
        Product managed = session().contains(product)
                ? product
                : session().get(Product.class, product.getId());
        if (managed != null) {
            session().delete(managed);
            return true;
        }
        return false;
    }

    @Override
    public boolean update(Product product) {
        session().merge(product);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Product findById(int id) {
        return session().get(Product.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return session()
                .createQuery("SELECT p FROM Product p LEFT JOIN FETCH p.category ORDER BY p.id",
                             Product.class)
                .list();
    }

    @Transactional(readOnly = true)
    public List<Product> findByCategory(int categoryId) {
        return session()
                .createQuery("SELECT p FROM Product p WHERE p.category.id = :catId",
                             Product.class)
                .setParameter("catId", categoryId)
                .list();
    }
}