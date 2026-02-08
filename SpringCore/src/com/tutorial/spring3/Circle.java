package com.tutorial.spring3;

public class Circle implements Shape
{
	private int radius;
	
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
		System.out.println("Circle drawn of radius "+getRadius());		
	}
	
	private void myInit()
	{
//		System.out.println("Circle bean initialized");
	}
	private void myCleanup()
	{
//		System.out.println("Circle bean destroyed");
	}
}
