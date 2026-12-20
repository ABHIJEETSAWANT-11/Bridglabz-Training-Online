public class MissingSeal{
    public static void main(String[] args){
        int[] arr={1,2,4,5,6};
        int n=arr.length+1;
        int sum=0;
        int expected=n*(n+1)/2;

        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        int missing=expected-sum;
        System.out.println("Missing Seal Number: "+missing);
    }
}