package com.tpe.HotelManagementSystem.repository.hibernate;

import com.tpe.HotelManagementSystem.config.HibernateUtil;
import com.tpe.HotelManagementSystem.domain.Guest;
import com.tpe.HotelManagementSystem.domain.Reservation;
import com.tpe.HotelManagementSystem.repository.ReservationRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ReservationRepositoryHibernateImpl implements ReservationRepository {
    @Override
    public void create(Reservation reservation) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.save(reservation);
            transaction.commit();
        }
    }

    @Override
    public Reservation findById(Integer id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Reservation reservation = (Reservation) session.get(Reservation.class, id);
            return reservation;
        }
    }

    @Override
    public void update(Reservation reservation) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.update(reservation);
            transaction.commit();
        }

    }

    @Override
    public void delete(Integer id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Reservation reservation = (Reservation) session.get(Reservation.class, id);
            if (reservation != null) {
                session.delete(reservation);
            }
            transaction.commit();
        }

    }

    @Override
    public List<Reservation> findAll() {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            String hql = "from Reservation";
            return session.createQuery(hql, Reservation.class).list();

        }

    }
}
