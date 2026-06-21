import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner in=new Scanner(System.in);

		System.out.println("Enter:");
		String s1=in.nextLine();
		System.out.println("Enter:");
		String s2=in.nextLine();
		int total=0;
		for(int i=0;i<s2.length();i++){
		    char ch=s2.charAt(i);
		    boolean value=false;
		    for(int k=0;k<i;k++){
		        if(s2.charAt(k)==ch){
		            value=true;
		            break;
		        }
		    }
		    if(value){
		        continue;
		    }
		    int count=0;
		    for(int j=0;j<s1.length();j++){
		        char a=s1.charAt(j);
		        if(ch==a){
		            count++;
		        }
		    }
		    total+=count;
		}
		System.out.print(total);
	}
}