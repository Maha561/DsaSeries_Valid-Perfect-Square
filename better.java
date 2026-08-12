import java.util.*;

public class Main {
    public static void main(String[] args) {
      

      int num = 1634;

      int root =(int) Math.sqrt(num);

      if(root*root==num){

        System.out.println("perfect square");
      }
      else{

        System.out.println("not a perfect square");
      }

    
    }
}
// tc O(1) but dont use this approch as i contains buildin function direct use , optimal - binary search 
