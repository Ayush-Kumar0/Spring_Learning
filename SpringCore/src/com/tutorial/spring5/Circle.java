package com.tutorial.spring5;

import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;

public class Circle implements Shape, ApplicationEventPublisherAware
{
	private int radius;
	private ApplicationEventPublisher publisher;
	
	public int getRadius()
	{
		return radius;
	}
	public void setRadius(int radius)
	{
		this.radius = radius;
	}
	
	@Override
	public void draw()
	{
		// Creating a new event to be published
		ApplicationEvent event=new CircleDrawEvent(this);
		// Publishing the event to be listened by listener
		publisher.publishEvent(event);
		
		System.out.println("Circle drawn");		
	}
	@Override
	public void setApplicationEventPublisher(ApplicationEventPublisher publisher)
	{
		// For getting the event-publisher
		this.publisher=publisher;
	}
}
