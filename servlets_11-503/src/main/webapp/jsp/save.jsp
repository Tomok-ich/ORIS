<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Добавление пользователей</title>
</head>
<body>
<h1>Добавление пользователей</h1>
<form action="${pageContext.request.contextPath}/save" method="post">
    <input type="hidden" name="count" value="${count}">
    <c:forEach begin="1" end="${count}" var="i">
        <fieldset>
            <legend>Пользователь ${i}</legend>
            <label>Имя <input name="name${i}" maxlength="100" required></label>
            <label>Фамилия <input name="surname${i}" maxlength="100" required></label>
            <label>Возраст <input type="number" name="age${i}" min="0" required></label>
            <label>Город <input name="city${i}" maxlength="100" required></label>
            <label>Телефон <input type="tel" name="phone${i}" maxlength="30" required></label>
            <label>Почта <input type="email" name="email${i}" maxlength="254" required></label>
        </fieldset>
    </c:forEach>
    <p><button type="submit">Сохранить</button></p>
</form>
<a href="${pageContext.request.contextPath}/console">Поиск пользователей</a>
</body>
</html>
