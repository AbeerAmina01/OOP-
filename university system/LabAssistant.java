public class LabAssistant extends Employee{
	private String lab;
	private int overtime;

	public LabAssistant(){}
	public LabAssistant(int Id, String name, double Salary, int overtime){
		super(Id, name,Salary);
		this.overtime = overtime;
	}
@Override
	public double calculateSalary(){
		return getSalary()+overtime;
	}
@Override 
	public void display(){
		System.out.println("ID:"+getId()+"\n Name:"+getName()+"\n Lab"+lab+ "\nOvertime:"+ overtime);
	}
}