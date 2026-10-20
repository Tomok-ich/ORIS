package ru.itis.repository;

import ru.itis.models.User;

import java.sql.SQLException;
import java.util.List;

public interface UsersRepository {
    int getUsersCount() throws SQLException;
    void saveAll(List<User> users) throws SQLException;
    List<User> findAllByCity(String city) throws SQLException;
    List<User> findAllByPhone(String phone) throws SQLException;
    List<User> findAllByEmail(String email) throws SQLException;
}
