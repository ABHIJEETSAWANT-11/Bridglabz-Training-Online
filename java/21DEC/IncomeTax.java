public class IncomeTax {
    public static void main(String[] args) {
        int salary = 1400000;
        double basetax = 0;

            if(salary <= 300000){
                basetax = 0;
            }else if(salary <= 700000){
                basetax = salary * 0.05;
            }else if(salary <= 1200000){
                basetax = salary * 0.10;
            }else{
                basetax = salary * 0.15;
            }

            double cess = basetax * 0.04;
            double totaltax = basetax + cess;
            double netincome = salary - totaltax;

        System.out.println("Base Tax: " + basetax);
        System.out.println("4% Cess: " + cess);
        System.out.println("Total Tax: " + totaltax);
        System.out.println("Net Income: " + netincome);
    }
}