import java.util.*;

public class Main {
    public static void main(String[] args) {
      
      int num = 16;

      boolean result = false;

      for(int i =1;i*i<=num;i++){

        if(i*i==num ){

          result = true;
          break;
        }
      }

      System.out.println(result);
    }
}

// tc O(n) 
