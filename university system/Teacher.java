public class Teacher extends Employee{
	private String subject;
	private int extraHours;

	public Teacher(){}
	public Teacher(int Id, String name, double Salary,String subject, int extraHours){
		super(Id, name,Salary);
		this.subject = subject;
		this.extraHours= extraHours;
	}
@Override 
	public double calculateSalary(){
		return extraHours+getSalary();
	}
@Override
	public void display(){
		System.out.println("ID:"+getId()+"\n Name:"+getName()+"\n Subject"+ subject+"\n Salary:"+getSalary());
	}
}