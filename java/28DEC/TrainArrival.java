public class TrainArrival {
    public static void main(String[] args) {

        int hour = 22;
        int minute = 45;
        int duration = 195;

        int total = hour * 60 + minute + duration;

        int days = total / 1440;
        int remaining = total % 1440;

        int hours = remaining / 60;
        int min = remaining % 60;

        System.out.println("Arrival Time: " + hours + ":" + min + " (+" + days + " day)");
    }
}