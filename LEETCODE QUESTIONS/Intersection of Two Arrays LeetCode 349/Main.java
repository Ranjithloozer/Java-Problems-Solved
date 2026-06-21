import java.util.*;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> resultSet=new HashSet<>();

        for(int num:nums1){
            set.add(num);
        }
        for(int num:nums2){
            if(set.contains(num)){
                resultSet.add(num);
            }
        }
        int[] result=new int[resultSet.size()];
        int i=0;
        for(int num:resultSet){
            result[i++]=num;
        }
        return result;
    }
}
public class Main
{
	public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    
    int n=in.nextInt();
    
    int[] nums1=new int[n];
    int[] nums2=new int[n];
    for(int i=0;i<nums1.length;i++){
        nums1[i]=in.nextInt();
    }
    for(int i=0;i<nums2.length;i++){
        nums2[i]=in.nextInt();
    }
   
    Solution sol=new Solution();
    System.out.print(Arrays.toString(sol.intersection(nums1,nums2)));
	}
}
 