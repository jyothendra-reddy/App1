package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddProductDAO 
{
	public int insertData(ProductBean pd)
	{
		int rowCount = 0;
		try
		{
			Connection con = DBConnect.connect();
			PreparedStatement pstmt = con.prepareStatement("insert into product values(?,?,?,?,?)");
			
			pstmt.setString(1, pd.getPcode());
			pstmt.setString(2, pd.getPname());
			pstmt.setString(3, pd.getPcompany());
			pstmt.setString(4, pd.getPprice());
			pstmt.setString(5, pd.getPquantity());
			
			rowCount = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
