package Arrays;
import java.util.Arrays;
public class Shuffle_array {
    public static void main(String [] args ) {
        //Print {1,1,2,2,3,3} from {1,2,3,1,2,3}
        int arr[] ={1,2,3,4,5,6};
        int ans[]= new int [arr.length];

    for (int i=0; i<arr.length; i ++){
        if(i%2==0) {
            ans[i] = arr[i];
        }
        else {
            ans[i]= arr[(i/2) + (arr.length/2) ];
        }
     }
    System.out.println("Given Array:" + Arrays.toString(arr) + "\nShuffled Array:" + Arrays.toString(ans));
    }
}
