package com.srms.service;

import com.srms.model.User;
import com.srms.repository.UserRepository;
import java.util.List;

public class UserService {

    private final UserRepository repository = new UserRepository();

    public List<User> getUsers() throws Exception {
        return repository.findAll();
    }

    public void addUser(User user) throws Exception {
        repository.saveAndReturnId(user);
    }

    public void updateUser(User user) throws Exception {
        repository.update(user);
    }

    public void deleteUser(int userId) throws Exception {
        repository.deleteById(userId);
    }

    public void resetPassword(int userId, String newPassword) throws Exception {
        repository.updatePassword(userId, newPassword);
    }
}