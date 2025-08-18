package dao;

import models.SpeciesSuggestion;
import utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class SpeciesSuggestionDAO {

    public void createSuggestion(SpeciesSuggestion suggestion) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(suggestion);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public List<SpeciesSuggestion> getPendingSuggestions() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "from SpeciesSuggestion s join fetch s.user where s.status = 'PENDING'", SpeciesSuggestion.class)
                    .list();
        }
    }

    public SpeciesSuggestion getSuggestionById(long suggestionId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(SpeciesSuggestion.class, suggestionId);
        }
    }

    public List<SpeciesSuggestion> getApprovedSuggestions() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "from SpeciesSuggestion s join fetch s.user where s.status = :status order by s.createdAt desc", SpeciesSuggestion.class)
                    .setParameter("status", SpeciesSuggestion.SuggestionStatus.APPROVED)
                    .list();
        }
    }

    public void updateSuggestionStatus(long suggestionId, String status) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            SpeciesSuggestion suggestion = session.get(SpeciesSuggestion.class, suggestionId);
            if (suggestion != null) {
                suggestion.setStatus(SpeciesSuggestion.SuggestionStatus.valueOf(status.toUpperCase()));
                session.update(suggestion);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}
