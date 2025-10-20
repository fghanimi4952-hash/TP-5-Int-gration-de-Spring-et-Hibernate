import dao.IDao;
import entities.Category;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        IDao<Product> productDao = (IDao<Product>) context.getBean("productDaoImpl");

        // 1️ Créer une catégorie
        Category category = new Category("Informatique");

        // 2️ Créer un produit lié à cette catégorie
        Product product = new Product();
        product.setName("Ordinateur Portable");
        product.setPrice(2500.0);
        product.setCategory(category);

        // 3️ Enregistrer le produit
        productDao.create(product);

        System.out.println(" Produit sauvegardé avec sa catégorie : " + product.getName() +
                " → " + product.getCategory().getName());
    }
}
