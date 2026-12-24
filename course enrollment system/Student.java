import java.util.List;

public class Student{
	private String name;
	private String rollNo;
	private int age;
	private String studyMode;
	private List<String> courses;

	public Student(String name, String rollNo, int age, String studyMode, List<String> courses){
		this.name = name;
		this.rollNo = rollNo;
		this.age = age;
		this.studyMode = studyMode;
		this.courses = courses;
		
	}
	public String getName(){
		return name;
	}
	public String getrollNo(){
		return rollNo;
	}
	public int getAge(){
		return age;
	}
	public String getstudyMode(){
		return studyMode;
	}
	public List<String> getCourses(){
		return courses;
	}
	public String toString(){
		return "Name"+getName()+"\nRoll No:"+getrollNo() + "\nAge:"+getage()+"\nStudy Mode:"+getstudyMode()+"\nCourse:"+getCourses();
	}
	

}