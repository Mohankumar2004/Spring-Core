package driver;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import configuration.MyConfiguration;
import objects.pojo.person;

public class driver {
	public static void main(String args[]) {
		ApplicationContext context= new AnnotationConfigApplicationContext(MyConfiguration.class);
		person person = context.getBean(person.class);
		person.drive();
	}
}
