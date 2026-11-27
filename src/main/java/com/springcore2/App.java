package com.springcore2;



import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class App {
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springcore2/config.xml");
		standalone temp=(standalone) context.getBean("Java");
		System.out.println(temp);
		System.out.println(temp.getCourse().getClass().getName());
		System.out.println(temp.getId().getClass().getName());
}
}