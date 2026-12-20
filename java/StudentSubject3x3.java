public class StudentSubject3x3 {
    public static void main(String[] args){
        int[][] arr={{80,70,90},{60,80,70},{100,90,80}};

        double avg=0;
        for(int i=0;i<3;i++){

            int sum=0;
            for(int j=0;j<3;j++){
                sum=sum+arr[i][j];
            }

            avg=sum/3.0;
            System.out.printf("Student "+(i+1)+" Avg: %.2f",avg);
            if(i<2) System.out.print(" | ");
        }

        System.out.println();

        double avg2=0;
        for(int j=0;j<3;j++){

            int sum2=0;
            for(int i=0;i<3;i++){
                sum2=sum2+arr[i][j];
            }

            avg2=sum2/3.0;
            System.out.printf("Subject "+(j+1)+" Avg: %.2f",avg2);
            if(j<2) System.out.print(" | ");
        }
    }
}