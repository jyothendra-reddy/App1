<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
	<h1>
		<%
			String data = (String)request.getAttribute("msg");
			out.println(data+"<br><br>");
		%>
		<a href="product.html">Add Product Details</a><br><br>
		<a href="view">View Product Details</a><br><br>
	</h1>
</body>
</html>