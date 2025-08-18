package dao;

import models.Like;
import models.Observation;
import models.User;
import utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class LikeDAO {

    public void addLike(long observationId, int userId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Observation observation = session.get(Observation.class, observationId);
            User user = session.get(User.class, userId);
            if (observation != null && user != null) {
                Like like = new Like();
                like.setObservation(observation);
                like.setUser(user);
                session.save(like);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void removeLike(long observationId, int userId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.createQuery("delete from Like where observation.id = :observationId and user.id = :userId")
                    .setParameter("observationId", observationId)
                    .setParameter("userId", userId)
                    .executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public long getLikeCount(long observationId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("select count(*) from Like where observation.id = :observationId", Long.class)
                    .setParameter("observationId", observationId)
                    .getSingleResult();
        }
    }

    public boolean isLiked(long observationId, int userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("select count(*) from Like where observation.id = :observationId and user.id = :userId", Long.class)
                    .setParameter("observationId", observationId)
                    .setParameter("userId", userId)
                    .getSingleResult() > 0;
        }
    }
}
