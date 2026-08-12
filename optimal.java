
public class Main {
    public static void main(String[] args) {


        int num = 16;

        int left =1;
        int right = num/2;
        int mid =0;
        int ans =0;

        while(left<=right){

            mid = left +(right-left)/2;

             ans = mid*mid;

            
            if(ans==num){

                System.out.println(mid);
                break;
            }
            else if (ans<num) {

                left = mid+1;


            }
            else{
                right = mid-1;
            }

        }

        if(ans!=num){
            System.out.println(" not found");
        }




    }
}
