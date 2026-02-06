package com.groupeisi.company.repository;

import com.groupeisi.company.entities.AccountEntity;

public class AccountRepository extends Repository<AccountEntity> implements IAcountRepository {

    @Override
    public AccountEntity login(String username, String password) {

        //return (AccountEntity) session.createQuery("SELECT account FROM AccountEntity account WHERE account.username="+username+" AND account.password="+password).getSingleResult();
        return (AccountEntity) session.createQuery("SELECT account FROM AccountEntity account WHERE account.username=:email AND account.password=:pwd")
                .setParameter("email", username)
                .setParameter("pwd", password)
                .getSingleResult();
    }
}
