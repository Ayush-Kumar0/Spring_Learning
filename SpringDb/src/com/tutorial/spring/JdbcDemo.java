package com.tutorial.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tutorial.spring.dao.JdbcDaoImpl1;
import com.tutorial.spring.dao.JdbcDaoImpl2;
import com.tutorial.spring.dao.JdbcDaoImpl3;
import com.tutorial.spring.dao.JdbcDaoImpl4;
import com.tutorial.spring.model.Circle;

public class JdbcDemo
{
	public static void main(String[] args)
	{
		ApplicationContext ctx=new ClassPathXmlApplicationContext("spring.xml");
		
		// JdbcDaoImpl2 jdbc2=ctx.getBean("jdbcDaoImpl2",JdbcDaoImpl2.class);
		// jdbc2.insertCircle(new Circle(3,"circle3"));
		// System.out.println(jdbc2.getAllCircles());
		
		// JdbcDaoImpl3 jdbc3=ctx.getBean("jdbcDaoImpl3",JdbcDaoImpl3.class);
		// System.out.println(jdbc3.getAllCircles());

		JdbcDaoImpl4 jdbc4=ctx.getBean("jdbcDaoImpl4",JdbcDaoImpl4.class);
		System.out.println(jdbc4.getCircleName(1));
	}
}
