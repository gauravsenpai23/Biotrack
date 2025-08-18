package dao;

import models.Follow;
import models.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import utils.HibernateUtil;

import java.util.List;

public class FollowDAO {

    public List<User> getFollowing(int userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "select f.followee from Follow f where f.follower.userId = :userId", User.class)
                    .setParameter("userId", userId)
                    .getResultList();
        }
    }

    public List<User> getFollowers(int userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "select f.follower from Follow f where f.followee.userId = :userId", User.class)
                    .setParameter("userId", userId)
                    .getResultList();
        }
    }

    public boolean isFollowing(int followerId, int followeeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "select count(f) from Follow f where f.follower.userId = :followerId and f.followee.userId = :followeeId", Long.class)
                    .setParameter("followerId", followerId)
                    .setParameter("followeeId", followeeId)
                    .getSingleResult() > 0;
        }
    }

    public void follow(int followerId, int followeeId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            User follower = session.get(User.class, followerId);
            User followee = session.get(User.class, followeeId);
            if (follower != null && followee != null) {
                Follow follow = new Follow(follower, followee);
                session.save(follow);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void unfollow(int followerId, int followeeId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.createQuery(
                    "delete from Follow f where f.follower.userId = :followerId and f.followee.userId = :followeeId")
                    .setParameter("followerId", followerId)
                    .setParameter("followeeId", followeeId)
                    .executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}
