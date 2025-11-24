package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/pps")
public class AddProductServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		ProductBean bean = new ProductBean();
		bean.setPcode(req.getParameter("pcode"));
		bean.setPname(req.getParameter("pname"));
		bean.setPcompany(req.getParameter("pcompany"));
		bean.setPprice(req.getParameter("pprice"));
		bean.setPquantity(req.getParameter("pquantity"));
		
		int rowCount = new AddProductDAO().insertData(bean);
		
		if(rowCount>0)
		{
			req.setAttribute("msg", "Product Record Inserted!!");
			req.getRequestDispatcher("InsertProduct.jsp").forward(req, res);
		}
		else
			throw new RuntimeException("Data not Inserted");
	} 
}
