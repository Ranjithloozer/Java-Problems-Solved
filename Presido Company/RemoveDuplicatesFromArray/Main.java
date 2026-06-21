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
            for(int i=0;i<n;i++)
            { 
                boolean value=false;
                for(int j=0;j<i;j++)
                { 
                    if(a[i]==a[j]){ 
                        value=true; 
                        break; 
                        
                    } 
                    
                } 
                if(!value)
                { 
                    System.out.print(a[i]+" "); 
                    
                } 
                
            } 
    } 
}