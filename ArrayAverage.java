public class ArrayAverage {
    
    public static void main(String[] args) {
        int [] arr={12,14,16,18};
        int sum=0;

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum/arr.length);
    }
}