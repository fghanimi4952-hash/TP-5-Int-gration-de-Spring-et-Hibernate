package util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

/**
 * Configuration Spring "Java Config" (pas de XML).
 * - Lit application.properties
 * - Crée DataSource, SessionFactory, TransactionManager
 * - Active le scan des composants (DAO...)
 */
@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = {"dao", "entities", "metier"})
@PropertySource("classpath:application.properties")
public class HibernateConfig {

    // ---- propriétés lues dans application.properties ----
    @Value("${spring.datasource.driver-class-name}") private String driverClassName;
    @Value("${spring.datasource.url}")              private String url;
    @Value("${spring.datasource.username}")         private String username;
    @Value("${spring.datasource.password}")         private String password;

    @Value("${spring.jpa.properties.hibernate.dialect}")     private String hibernateDialect;
    @Value("${spring.jpa.hibernate.ddl-auto}")               private String hbm2ddl;
    @Value("${spring.jpa.show-sql}")                         private String showSql;
    @Value("${spring.jpa.properties.hibernate.format_sql}")  private String formatSql;

    // ---- Beans Spring ----
    @Bean
    public DataSource dataSource() {
        var ds = new DriverManagerDataSource();
        ds.setDriverClassName(driverClassName);
        ds.setUrl(url);
        ds.setUsername(username);
        ds.setPassword(password);
        return ds;
    }

    @Bean
    public LocalSessionFactoryBean sessionFactory() {
        var factory = new LocalSessionFactoryBean();
        factory.setDataSource(dataSource());
        // Balaye le package des entités JPA
        factory.setPackagesToScan("entities");

        Properties props = new Properties();
        props.put("hibernate.dialect", hibernateDialect);
        props.put("hibernate.hbm2ddl.auto", hbm2ddl);
        props.put("hibernate.show_sql", showSql);
        props.put("hibernate.format_sql", formatSql);

        factory.setHibernateProperties(props);
        return factory;
    }

    @Bean
    public HibernateTransactionManager transactionManager() {
        var tx = new HibernateTransactionManager();
        tx.setSessionFactory(sessionFactory().getObject());
        return tx;
    }
}
