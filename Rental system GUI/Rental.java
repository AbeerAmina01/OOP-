public class Rental {

    // Private data members (Encapsulation)
    private String studentName;
    private String equipmentName;
    private int rentalDays;
    private double dailyRate;

    // Constructor
    public Rental(String studentName, String equipmentName,
                  int rentalDays, double dailyRate) {

        this.studentName = studentName;
        this.equipmentName = equipmentName;
        this.rentalDays = rentalDays;
        this.dailyRate = dailyRate;
    }

    // Calculate subtotal
    public double calculateSubtotal() {
        return dailyRate * rentalDays;
    }

    // Calculate discount
    public double calculateDiscount() {

        if (rentalDays >= 5) {
            return calculateSubtotal() * 0.15;
        }

        return 0.0;
    }

    // Calculate final amount
    public double calculateTotal() {
        return calculateSubtotal() - calculateDiscount();
    }

    // Display rental information
    @Override
    public String toString() {

        return "Student: " + studentName +
                "\nEquipment: " + equipmentName +
                "\nRental Days: " + rentalDays +
                "\nDaily Rate: Rs. " +
                String.format("%.2f", dailyRate) +
                "\nSubtotal: Rs. " +
                String.format("%.2f", calculateSubtotal()) +
                "\nDiscount: Rs. " +
                String.format("%.2f", calculateDiscount()) +
                "\nFinal Amount: Rs. " +
                String.format("%.2f", calculateTotal());
    }
}