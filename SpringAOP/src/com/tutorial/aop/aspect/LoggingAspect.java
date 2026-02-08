package com.tutorial.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
public class LoggingAspect
{
	@Before("execution(* get*())")
	public void LoggingAdvice()
	{
		System.out.println("@Before Logged");
	}
}
