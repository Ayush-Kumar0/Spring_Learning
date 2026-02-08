package com.tutorial.spring.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.annotation.Resource;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Component;

import com.tutorial.spring.model.Circle;

@Component
public class JdbcDaoImpl1
{
	@Autowired
	private DataSource dataSource;

	public Circle getCircle(int id)
	{
		Connection conn=null;
		try
		{
			conn=dataSource.getConnection();
			PreparedStatement ps=conn.prepareStatement("select * from circles where id=?");
			ps.setInt(1,id);
			
			Circle circle=null;
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				circle=new Circle(id,rs.getString("name"));
			}
			rs.close();
			ps.close();
			
			return circle;
		}
		catch(Exception e)
		{
			throw new RuntimeException(e);
		}
		finally
		{
			try {
				conn.close();
			}
			catch(SQLException e){}
		}
	}

}
