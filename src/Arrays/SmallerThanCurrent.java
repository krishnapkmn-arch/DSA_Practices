package Arrays;
//how many numbers in the array are smaller than
import java.util.Arrays;

public class SmallerThanCurrent {
    public static void main(String[] args) {
        int arr[]= {6,10,2,4,20};
        countSmalls(arr);
    }
    public static void countSmalls(int arr[]){
        int ans[]= new int[arr.length];

        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){

                if(arr[j]<arr[i]){
                    count++;

                }

            }ans[i]=count;




        }
        System.out.println(Arrays.toString(ans));
    }

}
