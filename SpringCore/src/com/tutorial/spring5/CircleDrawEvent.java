package com.tutorial.spring5;

import org.springframework.context.ApplicationEvent;

public class CircleDrawEvent extends ApplicationEvent
{

	public CircleDrawEvent(Object source)
	{
		super(source);
	}

	public String toString()
	{
		return "Circle draw event";
	}
}
