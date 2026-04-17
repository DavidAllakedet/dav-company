package com.groupeisi.company.config;

import java.io.IOException;
import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.AvailableSettings;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import com.groupeisi.company.entities.AccountEntity;
import com.groupeisi.company.entities.ProductEntity;
import com.groupeisi.company.entities.PurchasesEntity;
import com.groupeisi.company.entities.SalesEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class HibernateUtil {
    private static SessionFactory sessionFactory;
    private static Logger LOG = LoggerFactory.getLogger(HibernateUtil.class);

    private HibernateUtil() {

    }

    private static String getEnvOrProp(String envVar, String propKey, String defaultValue) {
        // First check environment variable
        String envValue = System.getenv(envVar);
        if (envValue != null && !envValue.isEmpty()) {
            LOG.info("Using environment variable {}: {}", envVar, envValue);
            return envValue;
        }

        // Then check properties file
        try {
            PropertiesReader reader = new PropertiesReader("application.properties");
            String propValue = reader.getProperty(propKey);
            if (propValue != null && !propValue.isEmpty()) {
                LOG.info("Using property {}: {}", propKey, propValue);
                return propValue;
            }
        } catch (IOException e) {
            LOG.warn("Could not load application.properties, using default: {}", defaultValue);
        }

        LOG.info("Using default value for {}: {}", propKey, defaultValue);
        return defaultValue;
    }

    public static SessionFactory getSessionFactory() {
        LOG.info("=== getSessionFactory() called ===");
        if (sessionFactory == null) {
            LOG.info("SessionFactory is null, initializing...");
            try {
                // Direct configuration for MySQL devcore user
                String dbUrl = "jdbc:mysql://localhost:3306/company_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
                String dbUser = "devcore";
                String dbPassword = "2techjoyYY!";

                LOG.info("Connecting to MySQL - URL: {}, User: {}", dbUrl, dbUser);

                Configuration configuration = new Configuration();

                Properties settings = new Properties();
                settings.put(AvailableSettings.DRIVER, "com.mysql.cj.jdbc.Driver");
                settings.put(AvailableSettings.URL, dbUrl);
                settings.put(AvailableSettings.USER, dbUser);
                settings.put(AvailableSettings.PASS, dbPassword);
                settings.put(AvailableSettings.DIALECT, "org.hibernate.dialect.MySQLDialect");
                settings.put(AvailableSettings.HBM2DDL_AUTO, "update"); // Changed from update to validate
                settings.put(AvailableSettings.SHOW_SQL, "true");
                settings.put(AvailableSettings.CURRENT_SESSION_CONTEXT_CLASS, "thread");

                configuration.setProperties(settings);
                configuration.addAnnotatedClass(AccountEntity.class);
                configuration.addAnnotatedClass(ProductEntity.class);
                configuration.addAnnotatedClass(PurchasesEntity.class);
                configuration.addAnnotatedClass(SalesEntity.class);

                LOG.info("Building ServiceRegistry...");
                ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties()).build();

                LOG.info("Building SessionFactory...");
                sessionFactory = configuration.buildSessionFactory(serviceRegistry);

                LOG.info("SessionFactory created successfully");
                return sessionFactory;

            } catch (Exception e) {
                LOG.error("Error creating SessionFactory: ", e);
                LOG.error("Database URL: {}", getEnvOrProp("DB_URL", "db.urlDev", "default"));
                LOG.error("Database User: {}", getEnvOrProp("DB_USER", "db.username", "default"));
            }
        }
        return sessionFactory;
    }
}