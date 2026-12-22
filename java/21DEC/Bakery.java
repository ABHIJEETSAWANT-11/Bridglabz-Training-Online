public class Bakery {
    public static void main(String[] args){
        int loaves = 3;
        int buns = 4;

        double loavesPrice = loaves * 40;
        double bunPrice = buns * 15;
        double bagFee = 5;
        double total = loavesPrice + bunPrice + bagFee;

        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n", loaves, loavesPrice);
        System.out.printf("Butter Buns (%d x Rs 15.00): Rs %.2f%n", buns, bunPrice);
        System.out.printf("Carry Bag Fee : Rs %.2f%n", bagFee);
        System.out.printf("Total Payable : Rs %.2f%n", total);
    }
}