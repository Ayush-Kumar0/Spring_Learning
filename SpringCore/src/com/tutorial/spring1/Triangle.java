package com.tutorial.spring1;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

public class Triangle implements Shape, ApplicationContextAware, BeanNameAware
{
	private String type;
	private int height;
	
	public Triangle(String type, int height)
	{
		super();
		this.type = type;
		this.height = height;
	}
	
	@Override
	public void draw()
	{
		System.out.println(type+" Triangle drawn of height "+height);		
	}

	@Override
	public void setBeanName(String beanName)
	{
//		This gets the bean name (id).
	}
	@Override
	public void setApplicationContext(ApplicationContext context) throws BeansException
	{
//		This gets the context instance.
	}
}
