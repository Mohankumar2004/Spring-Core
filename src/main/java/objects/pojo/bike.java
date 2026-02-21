package objects.pojo;

import org.springframework.stereotype.Component;

@Component
public class bike implements vehical{
	
	public bike() {
		System.out.println("bike created");
	}

	@Override
	public void start() {
		// TODO Auto-generated method stub
		System.out.println("Bike started");
		
	}

}
