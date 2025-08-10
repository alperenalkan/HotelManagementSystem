package com.tpe.HotelManagementSystem.repository.hibernate;

import com.tpe.HotelManagementSystem.config.HibernateUtil;
import com.tpe.HotelManagementSystem.domain.Room;
import com.tpe.HotelManagementSystem.repository.RoomRepository;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class RoomRepositoryHibernateImpl implements RoomRepository {

    @Override
    public void create(Room room) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            session.save(room);
            transaction.commit();

        }

    }

    @Override
    public Room findById(Integer id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Room room = session.get(Room.class, id);
            return room;
        }
    }

    @Override
    public void update(Room room) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            session.update(room);
            transaction.commit();
        }

    }

    @Override
    public void delete(Integer id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction transaction = session.beginTransaction();
            Room room = session.get(Room.class, id);
            if(room != null){
                session.delete(room);
            }
            transaction.commit();
        }

    }

    @Override
    public List<Room> findAll() {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            String hql = "from Room";
            return session.createQuery(hql, Room.class).list();
        }
    }
}
