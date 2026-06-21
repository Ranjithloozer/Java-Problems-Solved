import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner in=new Scanner(System.in);
		System.out.println("Enter:");
		int n=in.nextInt();
		int target=in.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++){
		    a[i]=in.nextInt();
		}
		int sum=0;
		for(int i=0;i<n;i++){
		    for(int j=i+1;j<n;j++){
		    if(a[i]+a[j]==target){
		        System.out.print(a[i]+" "+a[j]);
		    }
		    }
		}
	}
}
