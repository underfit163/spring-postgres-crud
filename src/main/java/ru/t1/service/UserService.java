package ru.t1.service;

import org.springframework.stereotype.Service;
import ru.t1.dao.UserDao;
import ru.t1.model.User;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User createUser(String username) {
        User user = new User(username);
        return userDao.save(user);
    }

    public Optional<User> getUserById(Long id) {
        return userDao.findById(id);
    }

    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    public boolean deleteUser(Long id) {
        return userDao.deleteById(id) > 0;
    }

    public boolean updateUser(User user) {
        return userDao.update(user) > 0;
    }
}
