import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner in=new Scanner(System.in);
		System.out.println("Enter:");
		int n=in.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++){
		    a[i]=in.nextInt();
		}
	
		int min=Integer.MAX_VALUE;
	     int dif=0;
	     for(int i=0;i<n;i++){
	         for(int j=i+1;j<n;j++){
	             dif=Math.abs(a[i]-a[j]);
	             if(dif<min){
	                min=dif;
	             }
	         }
	     }
	      System.out.println(min);
	}
}
