package com.tutorial.spring.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Component;

import com.tutorial.spring.model.Circle;

@Component
public class JdbcDaoImpl3
{
	private DataSource dataSource;
	private NamedParameterJdbcTemplate njdbcTemplate;	
	public DataSource getDataSource()
	{
		return dataSource;
	}
	@Autowired
	public void setDataSource(DataSource dataSource)
	{
		njdbcTemplate=new NamedParameterJdbcTemplate(dataSource);
	}

	public int getCirclesCount()
	{
		String sql="select count(*) from circles;";
		SqlParameterSource namedParameters=new MapSqlParameterSource();
		int count=njdbcTemplate.queryForInt(sql,namedParameters);
		return count;
	}
	
	public String getCircleName(int id)
	{
		String sql="select name from circles where id=:id";
		SqlParameterSource namedParameters=new MapSqlParameterSource()
				.addValue("id", id);
		String circleName=njdbcTemplate.queryForObject(sql,namedParameters,String.class);
		return circleName;
	}
	
	public Circle getCircle(int id)
	{
		String sql="select * from circles where id=:id";
		SqlParameterSource namedParameters=new MapSqlParameterSource()
				.addValue("id", id);
		return njdbcTemplate.queryForObject(sql, namedParameters, new CircleMapper());
	}
	
	public List<Circle> getAllCircles()
	{
		String sql="select * from circles";
		SqlParameterSource namedParameters=new MapSqlParameterSource();
		return njdbcTemplate.query(sql, namedParameters, new CircleMapper());
	}
	
	public void insertCircle(Circle circle)
	{
		String sql="insert into circles values (:id,:name)";
		SqlParameterSource namedParameters=new MapSqlParameterSource()
				.addValue("id", circle.getId())
				.addValue("name", circle.getName());
		njdbcTemplate.update(sql, namedParameters);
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
