import java.util.*;
public class Fifth {
    public void uns(int arr[]){
        Arrays.sort(arr);
        int left=0;
        int right =1;
        int maximum=0;
        while(right < arr.length){
            if(arr[right] == arr[right-1]){
                right++;
            }
            else{
             maximum=Math.max(maximum,(right - left + 1));
             right++;
            }

        }

    }
    public static void main(String[] args) {
        Fifth fifth=new Fifth();
        int arr[]={100,4,200,1,3,2};
        fifth.uns(arr);
    }
}
