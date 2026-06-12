package dam.aad.simulations.dao;

import dam.aad.simulations.model.User;
import dam.aad.simulations.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class UserDao {

    public void create(User user) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(user);
            transaction.commit();
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        }
    }

    public void listAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<User> users = session
                    .createQuery("FROM User", User.class)
                    .list();

            users.forEach(System.out::println);
        }
    }

    public void findById(long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            User user = session.find(User.class, id);

            if (user != null) {
                System.out.println(user);
            } else {
                System.out.println("Usuario no encontrado");
            }
        }
    }

    public boolean update(User user) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            User existingUser = session.find(User.class, user.getId());

            if (existingUser == null) {
                return false;
            }

            transaction = session.beginTransaction();
            existingUser.setName(user.getName());
            existingUser.setPassword(user.getPassword());
            transaction.commit();
            return true;
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        }
    }

    public boolean delete(long id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            User user = session.find(User.class, id);

            if (user == null) {
                return false;
            }

            transaction = session.beginTransaction();
            session.remove(user);
            transaction.commit();
            return true;
        } catch (RuntimeException e) {
            rollback(transaction);
            throw e;
        }
    }

    private void rollback(Transaction transaction) {
        if (transaction != null && transaction.isActive()) {
            transaction.rollback();
        }
    }
}
