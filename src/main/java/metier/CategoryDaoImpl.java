package metier;

import dao.IDao;
import entities.Category;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Repository
@Transactional
public class CategoryDaoImpl implements IDao<Category> {

    @Autowired
    private SessionFactory sessionFactory;

    private Session session() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public boolean create(Category category) {
        session().save(category);
        return true;
    }

    @Override
    public boolean delete(Category category) {
        Category managed = session().contains(category)
                ? category
                : session().get(Category.class, category.getId());
        if (managed != null) {
            session().delete(managed);
            return true;
        }
        return false;
    }

    @Override
    public boolean update(Category category) {
        session().merge(category);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public Category findById(int id) {
        return session().get(Category.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return session()
                .createQuery("FROM Category ORDER BY name", Category.class)
                .list();
    }
}
