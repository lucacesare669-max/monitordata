package it.itsbio.monitordata;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@RequestScoped
public class UserStore {

    @Inject
    private EntityManager em;

    @Transactional // modifiche al database
    public void create (User user){
        em.persist(user);   // persist aggiunge uno user
    }
}
