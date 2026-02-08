package com.tutorial.spring3;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class DisplayNameBeanPostProcessor implements BeanPostProcessor
{
	/* The post processing is done for every bean defined in configuration file.
	 * We can have multiple bean-post-processors.
	 * We can also define the order in which these bean-post-processors get executed. 
	 */
	@Override
	public Object postProcessAfterInitialization(Object beanObj, String beanName) throws BeansException
	{
		// Post Processor after the initialization
		System.out.println(beanName+" after initialization");
		return beanObj;
	}

	@Override
	public Object postProcessBeforeInitialization(Object beanObj, String beanName) throws BeansException
	{
		// Post Processor before initialization
		System.out.println(beanName+" before initialization");
		return beanObj;
	}

}
