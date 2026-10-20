package ru.itis.repository;

import ru.itis.models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UsersRepositoryJdbcImpl implements UsersRepository {
    private Connection connection;

    private static final String SQL_SELECT_COUNT = "select users_count from save_settings where id = 1";
    private static final String SQL_INSERT = "insert into users(first_name, last_name, age, city, phone, email) values (?,?,?,?,?,?)";
    private static final String SQL_SELECT = "select id, first_name, last_name, age, city, phone, email from users";
    private static final String SQL_SELECT_BY_CITY = SQL_SELECT + " where city = ?";
    private static final String SQL_SELECT_BY_PHONE = SQL_SELECT + " where phone = ?";
    private static final String SQL_SELECT_BY_EMAIL = SQL_SELECT + " where email = ?";

    public UsersRepositoryJdbcImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int getUsersCount() throws SQLException {
        Statement statement = connection.createStatement();
        try {
            ResultSet resultSet = statement.executeQuery(SQL_SELECT_COUNT);
            if (resultSet.next()) {
                return resultSet.getInt("users_count");
            }
            throw new SQLException("В таблице save_settings нет записи с id = 1");
        } finally {
            statement.close();
        }
    }

    @Override
    public void saveAll(List<User> users) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT);
        try {
            for (User user : users) {
                preparedStatement.setString(1, user.getName());
                preparedStatement.setString(2, user.getSurname());
                preparedStatement.setInt(3, user.getAge());
                preparedStatement.setString(4, user.getCity());
                preparedStatement.setString(5, user.getPhone());
                preparedStatement.setString(6, user.getEmail());
                preparedStatement.executeUpdate();
            }
        } finally {
            preparedStatement.close();
        }
    }

    @Override
    public List<User> findAllByCity(String city) throws SQLException {
        return findUsers(SQL_SELECT_BY_CITY, city);
    }

    @Override
    public List<User> findAllByPhone(String phone) throws SQLException {
        return findUsers(SQL_SELECT_BY_PHONE, phone);
    }

    @Override
    public List<User> findAllByEmail(String email) throws SQLException {
        return findUsers(SQL_SELECT_BY_EMAIL, email);
    }

    private List<User> findUsers(String sql, String value) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        try {
            preparedStatement.setString(1, value);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<User> users = new ArrayList<>();
            while (resultSet.next()) {
                Long id = resultSet.getLong("id");
                String name = resultSet.getString("first_name");
                String surname = resultSet.getString("last_name");
                Integer age = resultSet.getInt("age");
                String city = resultSet.getString("city");
                String phone = resultSet.getString("phone");
                String email = resultSet.getString("email");
                User user = new User(id, name, surname, age, city, phone, email);
                users.add(user);
            }
            return users;
        } finally {
            preparedStatement.close();
        }
    }
}
