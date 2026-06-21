public class Solution
{
	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		int n=in.nextInt();
        int[] a=new int[n];
        int k=in.nextInt();

        for(int i=0;i<a.length;i++){
            a[i]=in.nextInt();
        }
		int sum=0;
		double maxAvg=0;
		for(int i=0;i<k;i++){
		    sum=sum+a[i];
		}
		int maxSum=sum;
		
		for(int i=k;i<a.length;i++){
		    sum=sum-a[i-k]+a[i];
		    maxSum=Math.max(maxSum,sum);
		    maxAvg=maxSum/k;
		}
		System.out.println("Maximu sum "+maxAvg);
	}
}
