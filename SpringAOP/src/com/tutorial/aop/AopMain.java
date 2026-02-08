package com.tutorial.aop;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.tutorial.aop.service.ShapeService;

public class AopMain
{
	public static void main(String[] args)
	{
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("spring1.xml");
		ShapeService ss = context.getBean("shapeService", ShapeService.class);
		System.out.println(ss.getCircle().getName());
	}
}
