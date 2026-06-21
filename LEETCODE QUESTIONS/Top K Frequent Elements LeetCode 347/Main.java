import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num,0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));
        for(int key : map.keySet()){
            pq.offer(key);
            if(pq.size() > k) pq.poll();
        }
        int[] result = new int[k];
      for(int i = k-1; i >= 0; i--){
    result[i] = pq.poll();
}
     return result;

    }
}
public class Main
{
	public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    
    int n=in.nextInt();
    System.out.print("k value :");
     int k=in.nextInt();
    int[] nums=new int[n];
    for(int i=0;i<nums.length;i++){
        nums[i]=in.nextInt();
    }
   
    Solution sol=new Solution();
    System.out.print(Arrays.toString(sol.topKFrequent(nums,k)));
	}
}
