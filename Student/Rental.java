public class Rental{

	private String name;
	private String equipmentName;
	private int rentalDays;
	private double dailyRate;

		public Rental(String name, String equipmentName, int rentalDays, double dailyRate){
			this.name = name;
			this.equipmentName=equipmentName;
			this.rentalDays=rentalDays;
			this.dailyRate=dailyRate;

	}
		public double calculateSubtotal(){
			return rentalDays*dailyRate;
	}
		public double calculateDiscount(){
			if(rentalDays>5){
				return calculateSubtotal()*0.15;
			}	else{
				return 0;
			}	
	}
		public double calculateTotal(){
			return calculateSubtotal()-calculateDiscount();
	}
		public String toString(){
			return "Student Name: " + name + "\nEquipment Name: " + equipmentName +"\nRental Days: " + rentalDays + "\nDaily Rate: " + dailyRate +"\nSubtotal: " + 				calculateSubtotal() +"\nDiscount: " + calculateDiscount() +"\nFinal Amount: " + calculateTotal();

	}
}