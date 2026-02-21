package objects.pojo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class car2 implements vehical{
	
	//by using value annotation
//	@Value(value = "101")
//	private int id;
//	
	//by using value annotation
//	@Value(value = "${appname}")
//	private String name;
//	
//	@Value(value = "${appversion}")
//	private String appversion;
	
//	public car2( @Value("BMW") String name) {
//		
//		this.name = name;
//	}
//
//	public void setId(int id) {
//		this.id = id;
//	}

	public car2() {
		System.out.println("car created");
	}
	
	@Override
	public void start() {
		// TODO Auto-generated method stub
		
		System.out.println("Car started");
		
		//by using value annotation
//		System.out.println(id+"  "+name);
		
//		System.out.println(name+" "+appversion);
	}
	
}
