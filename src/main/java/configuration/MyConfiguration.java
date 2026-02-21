package configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "objects.pojo")
@PropertySource("classpath:application.properties")
public class MyConfiguration {
	
	
	
}
