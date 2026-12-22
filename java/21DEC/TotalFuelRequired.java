public class TotalFuelRequired{
    public static void main(String[] args){
        double distance = 240;
        double mileage = 16;
        double petrolPrice = 96;
        int friends = 4;

        double fuel = distance / mileage;
        double total = fuel * petrolPrice;
        double share = total / friends;

        System.out.printf("Fuel Needed : %.2f L%n", fuel);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", total);
        System.out.printf("Share Per Head : Rs %.2f%n", share);
    }
}