package ru.itis.serlets;

import ru.itis.models.User;
import ru.itis.repository.UsersRepository;
import ru.itis.repository.UsersRepositoryJdbcImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/console")
public class ConsoleServlet extends HttpServlet {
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
        req.getRequestDispatcher("/jsp/console.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String filter = req.getParameter("filter");
        String value = req.getParameter("value");
        if (value == null || value.trim().isEmpty()) {
            resp.sendError(400, "Введите значение для поиска");
            return;
        }

        value = value.trim();
        List<User> users;
        try {
            if ("city".equals(filter)) {
                users = usersRepository.findAllByCity(value);
            } else if ("phone".equals(filter)) {
                users = usersRepository.findAllByPhone(value);
            } else if ("email".equals(filter)) {
                users = usersRepository.findAllByEmail(value);
            } else {
                resp.sendError(400, "Неизвестный фильтр");
                return;
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        System.out.println("Поиск по полю " + filter);
        if (users.isEmpty()) {
            System.out.println("Пользователи не найдены");
        }
        for (User user : users) {
            System.out.println(user);
        }

        Cookie filterCookie = new Cookie("filter_cookie", filter);
        filterCookie.setMaxAge(30);
        resp.addCookie(filterCookie);
        resp.sendRedirect(req.getContextPath() + "/console");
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
