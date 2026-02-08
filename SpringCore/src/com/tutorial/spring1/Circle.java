package com.tutorial.spring1;

public class Circle implements Shape
{
	private Point center;
	private int radius;
	
	public Point getCenter()
	{
		return center;
	}
	public void setCenter(Point center)
	{
		this.center = center;
	}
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
		System.out.println("Circle drawn at "+center+" of radius "+getRadius());		
	}
}
