package com.groupeisi.company.config;

import java.util.Map;
import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.AvailableSettings;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import com.groupeisi.company.entities.AccountEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class HibernateUtil {
    private static SessionFactory sessionFactory;
    private static Logger LOG = LoggerFactory.getLogger(HibernateUtil.class);

    private HibernateUtil() {

    }

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                PropertiesReader reader = new PropertiesReader("application.properties");

                Configuration configuration = new Configuration();

                Properties settings = new Properties();
                settings.put(AvailableSettings.DRIVER, "com.mysql.cj.jdbc.Driver");

                settings.put(AvailableSettings.URL, reader.getProperty("db.urlDev"));
                settings.put(AvailableSettings.USER, reader.getProperty("db.username"));
                settings.put(AvailableSettings.PASS, reader.getProperty("db.password"));

                settings.put(AvailableSettings.DIALECT, "org.hibernate.dialect.MySQLDialect");
                //cette ligne est très importante: elle precise le mode de mise a jours de la bd
                settings.put(AvailableSettings.HBM2DDL_AUTO, "update");

                settings.put(AvailableSettings.SHOW_SQL, "true");
                settings.put(AvailableSettings.FORMAT_SQL, "true");

                settings.put(AvailableSettings.CURRENT_SESSION_CONTEXT_CLASS, "thread");

                configuration.setProperties(settings);
                configuration.addAnnotatedClass(AccountEntity.class);

                ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties()).build();
                sessionFactory = configuration.buildSessionFactory(serviceRegistry);

                return sessionFactory;

            } catch (Exception e) {
                LOG.error("Error : ", e);
            }
        }
        return sessionFactory;
    }
}