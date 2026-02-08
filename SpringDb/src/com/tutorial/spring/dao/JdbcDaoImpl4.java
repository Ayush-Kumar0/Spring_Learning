package com.tutorial.spring.dao;

import org.springframework.jdbc.core.simple.SimpleJdbcDaoSupport;
import org.springframework.stereotype.Component;

@Component
public class JdbcDaoImpl4 extends SimpleJdbcDaoSupport
{
	public String getCircleName(int id)
	{
		String sql="select name from circles where id=?";
		String circleName=this.getJdbcTemplate().queryForObject(sql, new Object[] {id}, String.class);
		return circleName;
	}
	
}
