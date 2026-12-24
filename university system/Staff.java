public class Staff extends Employee{
	private String department;
	private double bonus;

	public Staff(){}
	public Staff(int Id, String name, double Salary, String department, double bonus){
		super(Id,name,Salary);
		this.department = department;
		this.bonus = bonus;
	}
@Override
	public double calculateSalary(){
		return getSalary()+bonus;
	}
	public void display(){
		System.out.println("ID:"+getId()+"\n Name:"+getName()+"\n Department:"+department+"\n Salary:"+getSalary());
	}


}