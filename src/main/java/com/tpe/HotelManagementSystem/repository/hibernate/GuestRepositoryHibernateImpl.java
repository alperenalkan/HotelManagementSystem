package com.tpe.HotelManagementSystem.repository.hibernate;

import com.tpe.HotelManagementSystem.config.HibernateUtil;
import com.tpe.HotelManagementSystem.domain.Guest;
import com.tpe.HotelManagementSystem.domain.Hotel;
import com.tpe.HotelManagementSystem.repository.GuestRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class GuestRepositoryHibernateImpl implements GuestRepository {
    @Override
    public void create(Guest guest) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            session.save(guest);
            transaction.commit();
        }

    }

    @Override
    public Guest findById(Integer id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Guest guest = (Guest) session.get(Guest.class, id);
            return guest;
        }

    }

    @Override
    public void update(Guest guest) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            session.update(guest);
            transaction.commit();

        }

    }

    @Override
    public void delete(Integer id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            Guest guest = (Guest) session.get(Guest.class, id);
            session.delete(guest);
            transaction.commit();
        }

    }

    @Override
    public List<Guest> findAll() {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            String hql = "from Guest";
            return session.createQuery(hql, Guest.class).list();

        }

    }
}
