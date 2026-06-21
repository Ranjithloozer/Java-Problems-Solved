import java.util.*;
class Main {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        int[] ans=new int[n-k+1];
        
        for(int i=0;i<=n-k;i++){
            int max=nums[i];
            for(int j=i;j<i+k;j++){
                max=Math.max(max,nums[j]);
            }
            ans[i]=max;
        }
        return ans;
        
    }
    public static void main(String args[]){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int[] nums=new int[n];
        int k=in.nextInt();
        for(int i=0;i<n;i++){
            nums[i]=in.nextInt();
        }

        Main sol = new Main();
        int[] result = sol.maxSlidingWindow(nums, k);
        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}