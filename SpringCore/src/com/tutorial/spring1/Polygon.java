package com.tutorial.spring1;

import java.util.List;

public class Polygon implements Shape
{
	List<Point> points;
	
	public List<Point> getPoints()
	{
		return points;
	}
	public void setPoints(List<Point> points)
	{
		this.points = points;
	}
	
	@Override
	public void draw()
	{
		System.out.println("Points of polygon are:");
		for(Point p: points)
		{
			System.out.println(p);
		}
	}
}
