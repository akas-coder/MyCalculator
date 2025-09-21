<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Spring Boot JSP Calculator</title>
</head>
<body>
    <h2>Simple Calculator</h2>
    <form action="calculate" method="post">
        <input type="number" step="any" name="num1" placeholder="Enter number 1" required>
        <input type="number" step="any" name="num2" placeholder="Enter number 2" required>
        <select name="operation">
            <option value="add">+</option>
            <option value="sub">-</option>
            <option value="mul">*</option>
            <option value="div">/</option>
        </select>
        <button type="submit">Calculate</button>
    </form>

    <h3>
        <% if (request.getAttribute("result") != null) { %>
            Result: <%= request.getAttribute("result") %>
        <% } %>
    </h3>
</body>
</html>
