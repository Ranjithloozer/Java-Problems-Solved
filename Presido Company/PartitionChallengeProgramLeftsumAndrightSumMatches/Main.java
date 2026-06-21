import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner in=new Scanner(System.in);
		System.out.println("Enter:");
		int n=in.nextInt();
		int[] a=new int[n];
		long totalSum=0;
		for(int i=0;i<n;i++){
		    a[i]=in.nextInt();
		    totalSum+=a[i];
		}
		long leftSum=0,rightSum=0,count=0;
		int pivot=in.nextInt();
		for(int j=0;j<n-1;j++){
		    
		    rightSum=totalSum-leftSum-a[j];
		    if(leftSum==rightSum){
			   System.out.println(j);
			   break;
			}
		else{
		    leftSum+=a[j];
		}
		}

	}
}
