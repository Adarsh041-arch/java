package arrays;
import java.util.*;
class Solution{
    public void merge(int[] nums, int low, int mid, int high){
        ArrayList<Integer> temp = new ArrayList<>();
        int left=low;
        int right=mid+1;

        while(left<=mid && right<=high){
            if(nums[left] <= nums[right]){
                temp.add(nums[left]);
                left++;
            }
            else{
                temp.add(nums[right]);
                right++;
            }
        }

        while(left<=mid){
            temp.add(nums[left]);
            left++;
        }

        while(right<=high){
            temp.add(nums[right]);
            right++;
        }

        for(int i=low; i<=high; i++){
            nums[i]=temp.get(i-low);
        }
    }
    public void mS(int[] nums, int low, int high){
        if(low== high) return;
        int mid=low+(high-low)/2;
        mS(nums, low, mid);
        mS(nums, mid+1, high);

        merge(nums, low, mid, high);
    }
}
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }

        Solution obj = new Solution();

        nums = obj.mS(nums);

        for(int x : nums){
            System.out.print(x + " ");
        }
    }
}