package com.tutorial.spring4;

import javax.annotation.Resource;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.stereotype.Component;

@Component
/* This creates only 1 bean definition per Class in the spring container.
 * Its bean name will be 'triangle'.
 * we also need context:component-scan for it.
 * Other stereotype annotations are: @Controller, @Service, @Repository
 * */
public class Triangle implements Shape
{
	@Resource(name="pointA")
	/* @Resource is a similar to @Autowired but uses byName autowiring
	 * It can be used directly with member variables.
	 */
	private Point a;
	private Point b;
	private Point c;

	public Point getA()
	{
		return a;
	}
	public void setA(Point a)
	{
		this.a = a;
	}

	public Point getB()
	{
		return b;
	}
	@Resource(name="pointB")
	public void setB(Point b)
	{
		this.b = b;
	}

	public Point getC()
	{
		return c;
	}
	@Resource(name="pointC")
	public void setC(Point c)
	{
		this.c = c;
	}

	@Override
	public void draw()
	{
		System.out.println("Sides are: "+a+", "+b+", "+c);
	}
	
	
	
	@PostConstruct
	public void onInitialize()
	{
		System.out.println("Triangle initialized");
	}
	@PreDestroy
	// This annotation requires context.registerShutDownHook()
	public void onDestroy()
	{
		System.out.println("Triangle destroyed");
	}
}
