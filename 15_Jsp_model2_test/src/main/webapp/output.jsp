<%@ page import="test._5_jsp_model2_test.Bean" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

<%
    //값만 받는곳

    Bean info = (Bean) request.getAttribute("information");
    %>
<h1>-회원 정보 확인 -</h1>
<h1> 이름 : <%=info.getName()%></h1>
<h1> 나이 : <%=info.getAge()%></h1>
<h1>성별 : <%=info.getGender()%></h1>
<h1>관심사 : <%=info.getHobby()%></h1>


</body>
</html>
