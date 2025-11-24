<%@ page import="java.util.ArrayList"%>
<%@ page import="com.pack1.ProductBean"%>
<%@ page import="java.util.Iterator"%>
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
		<%
			ArrayList<ProductBean> pl = (ArrayList<ProductBean>)request.getAttribute("list");
			if(pl.size()==0)
			{
				out.println("<h1>There are no records in the Product table</h1><br><br>");
			}
			else
			{
				Iterator<ProductBean> i = pl.iterator();
				while(i.hasNext())
				{
					ProductBean pb = i.next();
					out.println("<h1>"+pb.getPcode()+" "+pb.getPname()+" "+pb.getPcompany()+" "+pb.getPprice()+" "+pb.getPquantity()+"<br></h1>");
				}
			}
		%>
		<jsp:include page="index.html"/>
</body>
</html>