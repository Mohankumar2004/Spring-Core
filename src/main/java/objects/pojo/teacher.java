package objects.pojo;

public class teacher {
	
	private Subjects subjects;
	
	
	public teacher() {
		System.out.println("teacher");
	}
	
	public String toString() {
		return "teacher";
	}

	public Subjects getSubjects() {
		return subjects;
	}

	public void setSubjects(Subjects subjects) {
		this.subjects = subjects;
	}
		
}
