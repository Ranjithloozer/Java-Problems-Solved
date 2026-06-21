import java.util.*;
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char[] a=s.toCharArray();
        char[] b=t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a,b);
}
}
public class Main
{
	public static void main(String[] args) {
	Scanner in=new Scanner(System.in);
	Solution sol=new Solution();
	String s=in.nextLine();
	String t=in.nextLine();
	System.out.print(sol.isAnagram(s,t));
	}
}
