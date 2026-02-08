package com.tutorial.spring.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.tutorial.spring.model.Circle;

@Component
public class JdbcDaoImpl2
{
	private DataSource dataSource;
	private JdbcTemplate jdbcTemplate;	
	public DataSource getDataSource()
	{
		return dataSource;
	}
	@Autowired
	public void setDataSource(DataSource dataSource)
	{
		jdbcTemplate=new JdbcTemplate(dataSource);
	}

	public int getCirclesCount()
	{
		String sql="select count(*) from circles;";
		int count=jdbcTemplate.queryForInt(sql);
		return count;
	}
	
	public String getCircleName(int id)
	{
		String sql="select name from circles where id=?";
		String circleName=jdbcTemplate.queryForObject(sql, new Object[] {id}, String.class);
		return circleName;
	}
	
	public Circle getCircle(int id)
	{
		String sql="select * from circles where id=?";
		return jdbcTemplate.queryForObject(sql, new Object[] {id}, new CircleMapper());
	}
	
	public List<Circle> getAllCircles()
	{
		String sql="select * from circles";
		return jdbcTemplate.query(sql, new CircleMapper());
	}
	
	public void insertCircle(Circle circle)
	{
		String sql="insert into circles values (?,?)";
		jdbcTemplate.update(sql, new Object[] {circle.getId(),circle.getName()});
	}
	
	private static final class CircleMapper implements RowMapper<Circle>
	{

		@Override
		public Circle mapRow(ResultSet resultSet, int rowNum) throws SQLException
		{
			Circle circle=new Circle();
			circle.setId(resultSet.getInt("id"));
			circle.setName(resultSet.getString("name"));
			return circle;
		}
		
	}
	
}
