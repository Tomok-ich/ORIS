package ru.itis.serlets;

import ru.itis.models.User;
import ru.itis.repository.UsersRepository;
import ru.itis.repository.UsersRepositoryJdbcImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/save")
public class SaveUsersServlet extends HttpServlet {
    private static final String DB_USERNAME = "postgres";
    private static final String DB_PASSWORD = "subd_240@";
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/testdb_11_503";

    private Connection connection;
    private UsersRepository usersRepository;

    @Override
    public void init() throws ServletException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new ServletException(e);
        }

        try {
            connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            usersRepository = new UsersRepositoryJdbcImpl(connection);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("count", usersRepository.getUsersCount());
            req.getRequestDispatcher("/jsp/save.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            int count = usersRepository.getUsersCount();
            if (!String.valueOf(count).equals(req.getParameter("count"))) {
                resp.sendError(400, "Количество пользователей изменилось. Обновите форму.");
                return;
            }

            List<User> users = new ArrayList<>();
            for (int i = 1; i <= count; i++) {
                String name = req.getParameter("name" + i);
                String surname = req.getParameter("surname" + i);
                String age = req.getParameter("age" + i);
                String city = req.getParameter("city" + i);
                String phone = req.getParameter("phone" + i);
                String email = req.getParameter("email" + i);

                if (isEmpty(name) || isEmpty(surname) || isEmpty(age) || isEmpty(city) || isEmpty(phone) || isEmpty(email)) {
                    resp.sendError(400, "Заполните все поля");
                    return;
                }

                User user = new User();
                user.setName(name.trim());
                user.setSurname(surname.trim());
                user.setAge(Integer.parseInt(age));
                user.setCity(city.trim());
                user.setPhone(phone.trim());
                user.setEmail(email.trim());
                users.add(user);
            }
            usersRepository.saveAll(users);
            resp.sendRedirect(req.getContextPath() + "/html/saved.html");
        } catch (NumberFormatException e) {
            resp.sendError(400, "Введите возраст числом");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    @Override
    public void destroy() {
        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
