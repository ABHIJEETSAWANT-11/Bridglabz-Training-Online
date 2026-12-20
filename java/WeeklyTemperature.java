public class WeeklyTemperature {
    public static void main(String[] args) {
        int[] temp = {4,-15,6,9,7,11};
        boolean danger = false;

        for(int i=0; i<temp.length; i++) {
            if(temp[i]<-10) {
                System.out.println("Skipped Glitch: "+temp[i]+" C");
                continue;
            }

            if(temp[i]>8) {
                System.out.println("Danger Spike Halted at Reading #"+(i+1)+" ("+temp[i]+" C)");
                danger = true;
                break;
            }
        }

        if(danger == false) {
            System.out.println("All Safe");
        }
    }
}