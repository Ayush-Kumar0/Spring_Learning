package com.tutorial.spring5;

import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class EventListener implements ApplicationListener
{

	@Override
	public void onApplicationEvent(ApplicationEvent event)
	{
		// Listens to all the events that occur in this application
		System.out.println("Event: "+event.toString());
	}

}
