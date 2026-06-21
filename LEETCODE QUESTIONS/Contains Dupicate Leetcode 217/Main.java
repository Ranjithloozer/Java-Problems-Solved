import java.util.*;
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        
    for(int num:nums){
        if(set.contains(num)){
            return true;
        }
        set.add(num);  
    }
        return false; 
    }
}
public class Main
{
	public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    Solution sol=new Solution();
    int n=in.nextInt();
    int[] num1=new int[n];
    int[] num2=new int[n];
    for(int i=0;i<num1.length;i++){
        num1[i]=in.nextInt();
    }
    for(int i=0;i<num2.length;i++){
        num2[i]=in.nextInt();
    }
System.out.println("Array 1 contains duplicate? " + sol.containsDuplicate(num1));
        System.out.println("Array 2 contains duplicate? " + sol.containsDuplicate(num2));	}
}
