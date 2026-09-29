package oop;

import oop.entities.User;
import oop.repositories.UserRepository;
import oop.repositories.UsersRepositoryJdbcImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class MainRepository {

    private static final String DB_USERNAME = "postgres";

    private static final String DB_PASSWORD = "subd_240@";

    private static final String DB_URL = "jdbc:postgresql://localhost:5432/testdb_11_503";

    public static void main(String[] args) throws SQLException {
        Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);

        UserRepository userRepository = new UsersRepositoryJdbcImpl(connection);

        List<User> users = Arrays.asList(
                new User(1L, "Ivan", "Osipov", 20),
                new User(2L, "Insaf", "Garifullin", 21),
                new User(3L, "Marat", "Valliulin", 20),
                new User(4L, "Dmitry", "Smirnov", 22),
                new User(5L, "Rinat", "Shafikov", 21),
                new User(6L, "Ilchan", "Sabirov", 23)
        );

        userRepository.saveAll(users);

        List<User> usersByAge = userRepository.findAllByAge(20);

        usersByAge.forEach(user -> System.out.println(user.getName() + " " + user.getSurname() + " " + user.getAge()));
    }
}