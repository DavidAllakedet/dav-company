package com.groupeisi.company.repository;

import com.groupeisi.company.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

public abstract class Repository<T> implements IRepository<T> {

    private static final Logger logger = LoggerFactory.getLogger(Repository.class);

    @Override
    public boolean create(T t) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.persist(t);
            tx.commit();

            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Create error", e);
            return false;
        }
    }

    @Override
    public boolean delete(String id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            T entity = session.get(getEntityClass(), id);

            if (entity != null) {
                session.remove(entity);
            }

            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Delete error", e);
            return false;
        }
    }

    @Override
    public boolean delete(String id, T t) {
        return delete(id);
    }

    @Override
    public boolean update(T t) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.merge(t);
            tx.commit();

            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.error("Update error", e);
            return false;
        }
    }

    @Override
    public T find(String id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(getEntityClass(), id);
        }
    }

    @Override
    public List<T> all() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<T> cq = cb.createQuery(getEntityClass());
            Root<T> root = cq.from(getEntityClass());

            cq.select(root);

            return session.createQuery(cq).getResultList();
        }
    }

    protected Class<T> getEntityClass() {
        return (Class<T>) ((java.lang.reflect.ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }
}