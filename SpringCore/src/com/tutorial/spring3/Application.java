package com.tutorial.spring3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application
{
	public static void main(String[] args)
	{		
		AbstractApplicationContext context=new ClassPathXmlApplicationContext("spring3.xml");
		context.registerShutdownHook(); // It tells the spring container to destroy beans on completion of this function
		Shape shape=(Shape)context.getBean("triangle1");
		shape.draw();
	}
}
