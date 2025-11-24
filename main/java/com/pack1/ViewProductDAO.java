package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewProductDAO 
{
public ArrayList<ProductBean> pl = new ArrayList<ProductBean>();
	
	public ArrayList<ProductBean> reterive()
	{
		try
		{
			Connection con = DBConnect.connect();
			PreparedStatement pstmt = con.prepareStatement("select * from product");
			ResultSet rs = pstmt.executeQuery();
			while(rs.next())
			{
				ProductBean bean = new ProductBean();
				bean.setPcode(rs.getString(1));
				bean.setPname(rs.getString(2));
				bean.setPcompany(rs.getString(3));
				bean.setPprice(rs.getString(4));
				bean.setPquantity(rs.getString(5));
				pl.add(bean);
			}
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		return pl;
	}
}
