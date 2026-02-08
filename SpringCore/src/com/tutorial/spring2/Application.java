package com.tutorial.spring2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application
{
	public static void main(String[] args)
	{		
		ApplicationContext context=new ClassPathXmlApplicationContext("spring2.xml");
		Shape shape=(Shape)context.getBean("triangle1");
		shape.draw();
	}
}
