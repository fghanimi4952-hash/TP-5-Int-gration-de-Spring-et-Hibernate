package metier;

import dao.IDao;
import entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implémentation DAO pour Product avec Hibernate.
 * Annotée @Repository pour que Spring la détecte.
 */
@Repository
@Transactional  // transactions autour de chaque méthode publique
public class ProductDaoImpl implements IDao<Product> {

    @Autowired
    private SessionFactory sessionFactory;

    /** Raccourci pratique */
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
        session().delete(product);
        return true;
    }

    @Override
    public boolean update(Product product) {
        session().update(product);
        return true;
    }

    @Override
    public Product findById(int id) {
        return session().get(Product.class, id);
    }

    @Override
    public List<Product> findAll() {
        return session()
                .createQuery("from Product", Product.class)
                .getResultList();
    }
}
