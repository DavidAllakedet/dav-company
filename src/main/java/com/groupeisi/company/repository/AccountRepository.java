package com.groupeisi.company.repository;

import com.groupeisi.company.config.HibernateUtil;
import com.groupeisi.company.entities.AccountEntity;
import org.hibernate.Session;

import javax.persistence.NoResultException;

public class AccountRepository extends Repository<AccountEntity> implements IAcountRepository {

    @Override
    public AccountEntity find(String id) {
        return super.find(id);
    }

    @Override
    public boolean delete(String id, AccountEntity t) {
        return super.delete(id);
    }

    @Override
    public AccountEntity login(String username, String password) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT account FROM AccountEntity account " +
                                    "WHERE account.username = :username " +
                                    "AND account.password = :password",
                            AccountEntity.class
                    )
                    .setParameter("username", username)
                    .setParameter("password", password)
                    .getSingleResult();

        } catch (NoResultException e) {
            return null;
        }
    }
}