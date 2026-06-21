import java.util.*;
class Solution {
    public int subarraySum(int[] nums, int k) {
       HashMap<Integer,Integer> map=new HashMap<>();
       map.put(0,1);
       int sum=0;
       int count=0;
       for(int num:nums){
        sum+=num;
        if(map.containsKey(sum-k)){
         count+=map.get(sum-k);
        }
        map.put(sum,map.getOrDefault(sum,0)+1);
       }
       return count;  
    }
}
public class Main
{
	public static void main(String[] args) {
	   Scanner in=new Scanner(System.in);
	   int n=in.nextInt();
	   int[] nums=new int[n];
	   System.out.print("Enter Array values")
	   for(int i=0;i<n;i++){
	       nums[i]=in.nextInt();
	   }
	   System.out.print("Enter k value")
	   int k=in.nextInt();
	   Solution sol=new Solution();
	   int result=sol.subarraySum(nums,k);
	   System.out.print("result is"+result);
	}
}
