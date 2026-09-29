package oop.repositories;

import oop.entities.User;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsersRepositoryJdbcImpl implements UserRepository{

    private Connection connection;

    private static final String SQL_SELECT_FROM_DRIVERS = "select id, first_name, last_name, age from drivers";

    public UsersRepositoryJdbcImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<User> findAll() throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(SQL_SELECT_FROM_DRIVERS);

        List<User> result = new ArrayList<>();

        while (resultSet.next()) {
            User user = new User(
                    resultSet.getLong(1),
                    resultSet.getString(2),
                    resultSet.getString("last_name"),
                    resultSet.getInt("age")
            );
            result.add(user);
        }
        return result;
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public void save(User entity) {

    }

    @Override
    public void saveAll(List<User> users) {
        String sql = "insert into drivers (id, first_name, last_name, age) values " +
                "(" + users.get(0).getId() + ", '" + users.get(0).getName() + "', '" + users.get(0).getSurname() + "', " + users.get(0).getAge() + "), " +
                "(" + users.get(1).getId() + ", '" + users.get(1).getName() + "', '" + users.get(1).getSurname() + "', " + users.get(1).getAge() + "), " +
                "(" + users.get(2).getId() + ", '" + users.get(2).getName() + "', '" + users.get(2).getSurname() + "', " + users.get(2).getAge() + "), " +
                "(" + users.get(3).getId() + ", '" + users.get(3).getName() + "', '" + users.get(3).getSurname() + "', " + users.get(3).getAge() + "), " +
                "(" + users.get(4).getId() + ", '" + users.get(4).getName() + "', '" + users.get(4).getSurname() + "', " + users.get(4).getAge() + "), " +
                "(" + users.get(5).getId() + ", '" + users.get(5).getName() + "', '" + users.get(5).getSurname() + "', " + users.get(5).getAge() + ")";

        try {
            Statement statement = connection.createStatement();
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(User entity) {

    }

    @Override
    public void remove(User entity) {

    }

    @Override
    public void removeById(Long id) {

    }

    @Override
    public List<User> findAllByAge(Integer age) {
        String sql = "select id, first_name, last_name, age from drivers where age = " + age;

        List<User> result = new ArrayList<>();

        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                User user = new User(
                        resultSet.getLong(1),
                        resultSet.getString(2),
                        resultSet.getString(3),
                        resultSet.getInt(4)
                );
                result.add(user);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
}