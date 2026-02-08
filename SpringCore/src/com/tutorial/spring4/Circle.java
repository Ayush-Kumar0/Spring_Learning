package com.tutorial.spring4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Required;
import org.springframework.context.MessageSource;

public class Circle implements Shape
{
	private Point center;
	private int radius;
	// The better way of using message source
	private MessageSource messageSource;
	
	public MessageSource getMessageSource()
	{
		return messageSource;
	}
	@Autowired
	public void setMessageSource(MessageSource messageSource)
	{
		this.messageSource = messageSource;
	}
	
	public Point getCenter()
	{
		return center;
	}
	@Autowired
	/* It autowires byType first and,
	 * on collision it goes to byName.
	 * If byName also fails then it checks for qualifier.
	 */
	@Qualifier("circleCenter")
	public void setCenter(Point center)
	{
		this.center = center;
	}
	public int getRadius()
	{
		return radius;
	}
	@Required
	/* This means radius is compulsory member variable.
	 * This will throw exception beforehand,
	 * instead of while the app is running.
	 */
	public void setRadius(int radius)
	{
		this.radius = radius;
	}
	
	@Override
	public void draw()
	{
		System.out.println(this.messageSource.getMessage("draw.circle", new Object[] {center,radius}, "Circle drawn", null));		
	}
}
