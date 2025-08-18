package dao;

import models.Species;
import utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class SpeciesDAO {

    public void createSpecies(Species species) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(species);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public List<Species> searchSpecies(String query) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Species where scientificName like :query or commonName like :query", Species.class)
                    .setParameter("query", "%" + query + "%")
                    .list();
        }
    }

    public Species getSpeciesById(int speciesId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Species.class, speciesId);
        }
    }
}
