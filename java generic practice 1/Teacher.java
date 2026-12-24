public class Teacher extends Person{
	private String subject;

		public Teacher(String name, String subject,int requestPriority){
			super(name, requestPriority);
			this.subject = subject;
}
		public String toString(){
			return "Teacher"+getName() +subject +", Request Priority:"+getrequestPriority();
}
}