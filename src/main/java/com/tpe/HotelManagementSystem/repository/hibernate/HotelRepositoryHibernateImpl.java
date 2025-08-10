package com.tpe.HotelManagementSystem.repository.hibernate;

import com.tpe.HotelManagementSystem.config.HibernateUtil;
import com.tpe.HotelManagementSystem.domain.Hotel;
import com.tpe.HotelManagementSystem.repository.HotelRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HotelRepositoryHibernateImpl implements HotelRepository {

    @Override
    public void create(Hotel hotel) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(hotel);
            tx.commit();
        }
    }

    @Override
    public Hotel findById(Integer id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Hotel.class, id);
        }
    }

    @Override
    public void update(Hotel hotel) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(hotel);
            tx.commit();
        }
    }

    @Override
    public void delete(Integer id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Hotel hotel = session.get(Hotel.class, id);
            if (hotel != null) {
                session.delete(hotel);
            }
            tx.commit();
        }
    }

    @Override
    public List<Hotel> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "from Hotel";
            return session.createQuery(hql, Hotel.class).list();
        }
    }
}
