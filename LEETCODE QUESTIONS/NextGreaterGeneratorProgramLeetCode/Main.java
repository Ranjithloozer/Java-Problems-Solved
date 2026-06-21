import java.util.*;
public class Main
{
	public static void nextGenerator(int[] arr) {
	for(int i=0;i<arr.length;i++){
	    int next=-1;
	    for(int j=i+1;j<arr.length;j++){
	        if(arr[j]>arr[i]){
	            next=arr[j];
	            break;
	        }
	    }
	      System.out.print(next+" ");
	}
	}
	public static void main(String args[]){
	    int arr[]={4,5,2,25};
	    nextGenerator(arr);
	}
}
