import java.util.Scanner;

public class StrongnumberRange {
    public static int factorialOfNumber(int num){
        int i=1;
        int fact=1;
          while(num>=i){
            fact=fact*i;
             i++;
          }
          return fact;
    }

    public static int strongNumber(int num){
        int sum=0;
         while(num>0){
            int rem=num%10;
            sum=sum+factorialOfNumber(rem);
            num=num/10;
         }
         return sum;
    }

    public static boolean checkStrongNumber(int num){
        if(num==strongNumber(num)){
            return true;
        }
        return false;

    }
       public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter range for num value : ");
        int num=sc.nextInt();
       for(int i=0;i<=num;i++){
        if(checkStrongNumber(i)){
            System.out.println(i);
        }
    }

    }
}
