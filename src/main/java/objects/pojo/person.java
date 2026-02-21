package objects.pojo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class person {

	@Autowired
	@Qualifier("car2")
	private vehical vehical;

	public person() {
		super();
		System.out.println("person created");
	}

	public void drive() {
		vehical.start();
	}	

}
