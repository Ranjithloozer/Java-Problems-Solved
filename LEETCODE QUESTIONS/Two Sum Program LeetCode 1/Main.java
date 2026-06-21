import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
       for(int i=0;i<nums.length;i++){
        for(int j=i+1;j<nums.length;j++){
            if((nums[i]+nums[j])==target){
                return new int[]{i,j};
            }
        }
       }
       return new int[]{};
    }
}
public class Main
{
	public static void main(String[] args) {
	    Scanner in=new Scanner(System.in);
		Solution sol=new Solution();
		int n=in.nextInt();
		int nums[]=new int[n];
		for(int i=0;i<nums.length;i++){
		    nums[i]=in.nextInt();
		}
		int target=in.nextInt();
		
		int[] result=sol.twoSum(nums,target);
		System.out.print(Arrays.toString(result));
	}
}
