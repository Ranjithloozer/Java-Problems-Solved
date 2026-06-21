public class Main
{
	public static void main(String[] args) {
		int[] a={2,1,5,3,2};
		int k=3;
		int sum=0;
		
		for(int i=0;i<k;i++){
		    sum=sum+a[i];
		}
		int maxSum=sum;
		
		for(int i=k;i<a.length;i++){
		    sum=sum-a[i-k]+a[i];
		    maxSum=Math.max(maxSum,sum);
		}
		System.out.println("Maximu sum "+maxSum);
	}
}
