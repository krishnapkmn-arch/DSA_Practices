package Arrays;

public class running_Sum1D {
    public static void main(String []args){
        //given array
        int arr[]= {1,2,3,4,5};
        int sum=0;
        for (int n: arr){
            sum = sum + n;
        }
        System.out.println("Summation of all the elements of your arrays is : "+ sum);
    }
}
