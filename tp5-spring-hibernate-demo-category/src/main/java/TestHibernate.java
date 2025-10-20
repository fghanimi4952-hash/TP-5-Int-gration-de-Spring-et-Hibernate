import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import util.HibernateConfig;

/**
 * Petit test de configuration : vérifie que les beans existent.
 */
public class TestHibernate {
    public static void main(String[] args) {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(HibernateConfig.class);

        SessionFactory sf = ctx.getBean(SessionFactory.class);
        System.out.println(sf != null
                ? " SessionFactory is configured correctly."
                : " SessionFactory not found.");

        HibernateTransactionManager tx = ctx.getBean(HibernateTransactionManager.class);
        System.out.println(tx != null
                ? " Transaction Manager is configured correctly."
                : " Transaction Manager not found.");
    }
}
