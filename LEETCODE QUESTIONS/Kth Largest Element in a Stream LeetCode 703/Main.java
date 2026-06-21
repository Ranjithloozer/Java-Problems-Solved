import java.util.*;
class KthLargest {
   PriorityQueue<Integer> a=new PriorityQueue<>();
   int k;
    public KthLargest(int k, int[] nums) {
       this.k=k;
        for(int num:nums){
            a.add(num);   //insert values into the queue
            if(a.size()>k){  //check size if grater than k then 
                a.poll(); //remove smallest element
            }
        }
    } 
    public int add(int val) {  
        a.add(val);   //insert values 
        if(a.size()>k){  //check condition
            a.poll();  //removes smallest  
        }
        return a.peek();    //dsiplays 
    }
}
public class Main
{
public static void main(String[] args) {
        int[] nums = {4, 5, 8, 2};

        KthLargest sol = new KthLargest(3, nums);
        System.out.println(sol.add(3));   // 4
        System.out.println(sol.add(5));   // 5
        System.out.println(sol.add(10));  // 5
        System.out.println(sol.add(9));   // 8
        System.out.println(sol.add(4));   // 8
    }
}
// the peek that shows the smalllest element in the queue in that based on the k element size 
//it takes the element ,example if k=2 the it takes the third largest number
