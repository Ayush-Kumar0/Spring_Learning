package com.tutorial.spring2;

public class Triangle implements Shape
{
	int a,b,c;
	
	public int getA()
	{
		return a;
	}

	public void setA(int a)
	{
		this.a = a;
	}

	public int getB()
	{
		return b;
	}

	public void setB(int b)
	{
		this.b = b;
	}

	public int getC()
	{
		return c;
	}

	public void setC(int c)
	{
		this.c = c;
	}

	@Override
	public void draw()
	{
		System.out.println("Sides are: "+a+", "+b+", "+c);
	}

}
