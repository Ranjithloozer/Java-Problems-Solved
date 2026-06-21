import java.util.*;
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> a=new PriorityQueue<>();
        for(int num:nums){
            a.offer(num); //insert values into queue
           if(a.size()>k){ //check if size greater than k then remove
            a.poll();
           }
        }
        return a.peek(); //display the ouput
    }
}
public class Main
{
	public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    int n=in.nextInt();
        
    int[] nums=new int[n];
    System.out.println("array values is ");
    for(int i=0;i<nums.length;i++){
        nums[i]=in.nextInt();
    }
        System.out.print("K value is: ");
        int k=in.nextInt();
    Solution sol=new Solution();
    System.out.print(sol.findKthLargest(nums,k));
	}
}
