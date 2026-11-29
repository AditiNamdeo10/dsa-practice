import java.util.ArrayList;
import java.util.Collections;

class Leaders_in_an_array{
    public static ArrayList<Integer> leadersInAnArray(int[] arr){
        int n=arr.length;
        int max=arr[n-1];
        
        ArrayList <Integer> ans = new ArrayList<>();
        ans.add(max);

        for(int i=n-1; i>=0; i--){

            if(arr[i]>max){
                max=arr[i];
                ans.add(max);
            }
        }
        Collections.reverse(ans);
        return ans;
    }

    public static void main(String [] args){
        int [] arr= {10,22,12,3,0,6};
        ArrayList<Integer> result= leadersInAnArray(arr);
        System.out.println(result);

    }
}