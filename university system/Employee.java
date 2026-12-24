public abstract class Employee{
	private int Id;
	private String name;
	private double salary;

	public Employee(){}
	public Employee(int Id, String name, double Salary){
		this.Id = Id;
		this.name = name;
		this.salary = salary;
	}
	public int getId(){
		return Id;
	}
	public String getName(){
		return name;
	}
	public double getSalary(){
		return salary;
	}
	public abstract double calculateSalary();

	public void display(){
		System.out.println("ID:"+Id+"\n Name:"+name);
	}
}