public class Person implements Comparable<Person>{
	private String name;
	private int requestPriority;

		public Person(String name, int requestPriority){
			this.name = name;
			this.requestPriority=requestPriority;
}
		public String getName(){
			return name;
}
		public int getrequestPriority(){
			return requestPriority;
}
		public int compareTo(Person other){
		   return Integer.compare(this.requestPriority, other.requestPriority);
}
}