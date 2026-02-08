package com.tutorial.spring4;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application
{
	public static void main(String[] args)
	{		
		AbstractApplicationContext context=new ClassPathXmlApplicationContext("spring4.xml");
		context.registerShutdownHook();
		Shape shape=(Shape)context.getBean("circle1");
		shape.draw();
		// System.out.println(context.getMessage("message1", null, "Hi World", null));
	}
}
