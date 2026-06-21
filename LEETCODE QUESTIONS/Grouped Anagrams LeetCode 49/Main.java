import java.util.*;
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       if(strs.length==0){
        return null;
       } 
       HashMap<String,List<String>> map=new HashMap<>();
       for(String s:strs){
       char[] arr=s.toCharArray();
       Arrays.sort(arr);
       String key=new String(arr);
       if(!map.containsKey(key)){
     map.put(key, new ArrayList<>());
       }
        map.get(key).add(s);
       }
      return new ArrayList<>(map.values());
    }
}
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of strings: ");
        int n = sc.nextInt();
        String[] strs = new String[n];
        System.out.println("Enter the strings:");
        for (int i = 0; i < n; i++) {
            strs[i] = sc.next();
        }
        Solution sol = new Solution();
        List<List<String>> result = sol.groupAnagrams(strs);
        System.out.println("Grouped Anagrams:");
        for (List<String> group : result) {
            System.out.println(group);
        }
    }
}