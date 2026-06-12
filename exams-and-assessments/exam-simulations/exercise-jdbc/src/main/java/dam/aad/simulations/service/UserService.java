package dam.aad.simulations.service;

import dam.aad.simulations.dao.UserDao;
import dam.aad.simulations.model.User;

import java.sql.SQLException;

public class UserService {

    private final UserDao userDao = new UserDao();

    public void create(User user) throws SQLException {
        userDao.create(user);
    }

    public void listAll() throws SQLException {
        userDao.listAll();
    }

    public void findById(long id) throws SQLException {
        userDao.findById(id);
    }

    public boolean update(User user) throws SQLException {
        return userDao.update(user);
    }

    public boolean delete(long id) throws SQLException {
        return userDao.delete(id);
    }
}
