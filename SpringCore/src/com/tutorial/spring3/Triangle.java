package com.tutorial.spring3;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

// This way of using Lifecycle callbacks makes dependency to spring frameword.
// Should use dependency injection way of Lifecycle callbacks.
public class Triangle implements Shape, InitializingBean,DisposableBean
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

	
	@Override
	public void afterPropertiesSet() throws Exception
	{
		// Called when the bean is initialized (not created)
//		System.out.println("Triangle bean initialized");
	}

	@Override
	public void destroy() throws Exception
	{
		// Called when bean is destroyed
//		System.out.println("Triangle bean destroyed");
		
	}

}
