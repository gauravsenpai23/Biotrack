package dao;

import models.Observation;
import utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ObservationDAO {

    public void createObservation(Observation observation) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(observation);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public Observation getObservationById(long observationId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "from Observation o join fetch o.user where o.observationId = :observationId", Observation.class)
                    .setParameter("observationId", observationId)
                    .uniqueResult();
        }
    }

    public List<Observation> getObservationsForUser(int userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Observation where user.id = :userId order by createdAt desc", Observation.class)
                    .setParameter("userId", userId)
                    .list();
        }
    }

    public List<Observation> getFeedObservations(int userId, int limit, int offset) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "from Observation o " +
                    "join fetch o.user " +
                    "left join fetch o.likes " +
                    "where o.user.userId in (select f.followee.userId from Follow f where f.follower.userId = :userId) or o.user.userId = :userId " +
                    "order by o.createdAt desc", Observation.class)
                    .setParameter("userId", userId)
                    .setFirstResult(offset)
                    .setMaxResults(limit)
                    .list();
        }
    }

    public List<Observation> getAllObservations(int limit, int offset) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "from Observation o join fetch o.user left join fetch o.likes order by o.createdAt desc", Observation.class)
                    .setFirstResult(offset)
                    .setMaxResults(limit)
                    .list();
        }
    }

    public List<Observation> getRecentObservations(int limit, int offset) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "from Observation o join fetch o.user left join fetch o.likes order by o.createdAt desc", Observation.class)
                    .setFirstResult(offset)
                    .setMaxResults(limit)
                    .list();
        }
    }

    public List<Observation> searchObservationsBySpecies(String speciesName, int limit, int offset) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Long> observationIds = session.createQuery(
                    "select o.observationId from Observation o join o.species s where s.scientificName like :name or s.commonName like :name order by o.createdAt desc", Long.class)
                    .setParameter("name", "%" + speciesName + "%")
                    .setFirstResult(offset)
                    .setMaxResults(limit)
                    .list();

            if (observationIds.isEmpty()) {
                return Collections.emptyList();
            }

            List<Observation> observations = session.createQuery(
                    "select distinct o from Observation o join fetch o.user left join fetch o.likes where o.observationId in (:ids)", Observation.class)
                    .setParameterList("ids", observationIds)
                    .list();

            observations.sort(Comparator.comparing(o -> observationIds.indexOf(o.getObservationId())));

            return observations;
        }
    }

    public List<Observation> getObservationsFilteredByLikes(int limit, int offset) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Long> observationIds = session.createQuery(
                    "select o.observationId from Observation o left join o.likes l group by o.observationId order by count(l) desc, o.createdAt desc", Long.class)
                    .setFirstResult(offset)
                    .setMaxResults(limit)
                    .list();

            if (observationIds.isEmpty()) {
                return Collections.emptyList();
            }

            List<Observation> observations = session.createQuery(
                    "select distinct o from Observation o join fetch o.user left join fetch o.likes where o.observationId in (:ids)", Observation.class)
                    .setParameterList("ids", observationIds)
                    .list();

            observations.sort(Comparator.comparing(o -> observationIds.indexOf(o.getObservationId())));

            return observations;
        }
    }
}