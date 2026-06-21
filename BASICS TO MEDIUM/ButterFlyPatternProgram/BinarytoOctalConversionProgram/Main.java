import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	
	    Scanner in=new Scanner(System.in);
		System.out.println("Enter binary num");
	String bin=in.nextLine();
	int values;
	String hex=" ";
	   while(bin.length()%4!=0){
	       bin="0"+bin;
	   }
	   for(int i=0;i<bin.length();i=i+4)
	   {
	       values=0;
	       values+=(bin.charAt(i)-'0')*8;
	       values+=(bin.charAt(i+1)-'0')*4;
	       values+=(bin.charAt(i+2)-'0')*2;
	       values+=(bin.charAt(i+3)-'0')*1;
	       hex=hex+values;

	   }
	   System.out.print(hex);
	}
}
