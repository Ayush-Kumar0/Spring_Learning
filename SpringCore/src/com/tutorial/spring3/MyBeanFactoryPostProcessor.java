package com.tutorial.spring3;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;

/* Application context itself uses BeanFactory class internally,
 * so this post processor will be called inevitably.
 */
public class MyBeanFactoryPostProcessor implements BeanFactoryPostProcessor
{

	@Override
	public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException
	{
		// Called when the bean factory is initialized
		System.out.println("Spring Bean Factory initialized.");
		
	}

}
