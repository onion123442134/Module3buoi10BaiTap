<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Result</title>
</head>
<body>
<h2>Result:</h2>

<%
    String error = (String) request.getAttribute("error");
    if (error != null) {
%>
<p style="color:red;"><b><%= error %></b></p>
<%
} else {
    double first = (Double) request.getAttribute("first");
    double second = (Double) request.getAttribute("second");
    String operator = (String) request.getAttribute("operator");
    double result = (Double) request.getAttribute("result");

    String symbol = "";
    switch (operator) {
        case "add": symbol = "+"; break;
        case "sub": symbol = "-"; break;
        case "mul": symbol = "*"; break;
        case "div": symbol = "/"; break;
    }
%>
<p><%= first %> <%= symbol %> <%= second %> = <%= result %></p>
<%
    }
%>

<a href="index.jsp">← Quay lại</a>
</body>
</html>
