package springdemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import objects.pojo.car;

public class applicationcontext {

	public static void main(String[] args) {
//		ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
//		car car = (car) context.getBean("car");
//        car.start();
		
		ConfigurableApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
		
	}

}
