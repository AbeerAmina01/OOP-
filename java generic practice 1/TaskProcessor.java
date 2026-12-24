public class TaskProcessor <T extends Comparable<T>>{
	
	public int myCompare(T first, T second){
		return first.compareTo(second);
}
	public T processTask(T first, T second){
		int result = myCompare(first, second);
		T selected;

		if (result> 0){
			selected = first;
			System.out.println("First has higher priority."); 
	}	else if(result<0){
			selected = second;
			System.out.println("Second has higher priority.");
	}	else {
			selected = first;
			System.out.println("Equal priority; choosing the first item.");
	}
		System.out.println("Process First:"+selected);
		return selected;

}
}