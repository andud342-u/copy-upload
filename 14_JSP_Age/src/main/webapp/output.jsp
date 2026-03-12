<%@ page import="com.my.age.Bean" %><%--
  Created by IntelliJ IDEA.
  User: a1111
  Date: 2026. 3. 11.
  Time: 오후 5:56
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
  Bean bb = (Bean)request.getAttribute("bean");
%>

<%=bb.getBirth()%>년생 이시군요, 당신의 나이는<%=bb.getAge()%>살 입니다.

</body>
</html>
