import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager{
	private String filePath;

	public FileManager(String filePath){
		this.filePath = filePath;
	}
	public void save(Student student)throws IO Exception{
		BufferedWriter bw = new BufferedWriter(new FileWriter(filePath,true));
		bw.write(Student.getName()+"|"+Student.getrollNo()+"|"+Student.getAge()+"|"+Student.getstudyMode()+"|"+Student.getcourses());

		bw.newLine();
		bw.close();
	}
	public List<String> readAll(){
		list<Student> students=new ArrayList<>();
		BufferedReader br = new BufferedReader(new FileReader(filePath));
		String line;
 		while((line = br.readLine())!=null){
			String[] data= line.split("\\|",-1);
			if(data.length ==5){
			}try{
				String name = data[0];
				String rollNo= data[1];
				int age = Integer.parseint(data[2]);
				String mode = data[3];
				List<String> courses = new ArrayList<>():
				if(!data[4].isEmpty()){
					for(String course : data[4].split(",")){
						courses.add(course);
					}
				} 
				Student student = new Student(name,rollNo,age,mode,courses);
				Students.add(student);
			}catch(NumberFormatException){
				System.out.println("Invalid");
			}
		}
	}
		br.close();
		return Students;

	public String findbyrollNo(String rollNo){
			List<String> students =raedAll();
			for(Students s: students){
				if(s.getrollNo().equalsIgnorecasse(rollNo)){
				      return s.tostring():
				}
			}
			return "Student Not Found."
	}

}