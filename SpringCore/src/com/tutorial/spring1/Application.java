package com.tutorial.spring1;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.FileSystemResource;

public class Application
{
	public static void main(String[] args)
	{
		/* BeanFactory factory=new XmlBeanFactory(new FileSystemResource("spring.xml"));
		 * Shape circle=(Shape)factory.getBean("circle");
		 * If used, "spring.xml" should be at the outermost location of workspace.
		 * It is a little less costly than ApplicationContext but provides less features.
		 */
		
		ApplicationContext context=new ClassPathXmlApplicationContext("spring1.xml");
		Shape shape=(Shape)context.getBean("polygon");
		shape.draw();
	}
}
