<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Поиск пользователей</title>
</head>
<body>
<h1>Поиск пользователей</h1>
<form action="${pageContext.request.contextPath}/console" method="post">
    <label>Искать по полю
        <select name="filter">
            <option value="city">Город</option>
            <option value="phone" ${cookie.filter_cookie.value == 'phone' ? 'selected' : ''}>Телефон</option>
            <option value="email" ${cookie.filter_cookie.value == 'email' ? 'selected' : ''}>Почта</option>
        </select>
    </label>
    <label>Значение <input name="value" required></label>
    <button type="submit">Найти</button>
</form>
<p>Результаты поиска выводятся в консоль Tomcat.</p>
<a href="${pageContext.request.contextPath}/save">Добавление пользователей</a>
</body>
</html>
