package dam.aad.simulations.service;

import dam.aad.simulations.dao.UserDao;
import dam.aad.simulations.model.User;

public class UserService {

    private final UserDao userDao = new UserDao();

    public void create(User user) {
        userDao.create(user);
    }

    public void listAll() {
        userDao.listAll();
    }

    public void findById(long id) {
        userDao.findById(id);
    }

    public boolean update(User user) {
        return userDao.update(user);
    }

    public boolean delete(long id) {
        return userDao.delete(id);
    }
}
