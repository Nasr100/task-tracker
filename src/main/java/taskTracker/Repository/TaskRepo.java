package main.java.taskTracker.Repository;

import main.java.taskTracker.HybernateUtil;
import main.java.taskTracker.model.Task;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskRepo {
    //add task

    public void save(Task t){
        Transaction transaction = null;
        try (Session session =HybernateUtil.getSessionFactory().openSession()){
                transaction = session.beginTransaction();
                session.persist(t);
                transaction.commit();
        } catch (Exception e) {
            if(transaction != null){
                transaction.rollback();
            }
            e.printStackTrace();
        }

    }

    public Task findbyId(int taskId) throws SQLException {
       try (Session session = HybernateUtil.getSessionFactory().openSession()){
            return session.find(Task.class,taskId);
       }
    }

    public int delete(int taskId){
        Transaction transaction = null;
        try (Session session = HybernateUtil.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            Task t = session.find(Task.class,taskId);
            if(t!=null){
                session.remove(t);
                transaction.commit();
            }
            return taskId;
        }catch (Exception e){
            if(transaction!=null){
                transaction.rollback();
            }
            e.printStackTrace();
            return -1;
        }
    }

    public List<Task> findAll(){
        try (Session session = HybernateUtil.getSessionFactory().openSession()){
            return  session.createQuery("From Task ", Task.class).getResultList();
        }
    }

    public long update(Task newTask) throws SQLException {
        Transaction transaction = null;
        try (Session session = HybernateUtil.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            session.merge(newTask);
            transaction.commit();
            return newTask.getId();

        } catch (Exception e) {
            if(transaction!=null){
                transaction.rollback();
            }
            e.printStackTrace();
            return -1;
        }


    }

}
