import java.util.Scanner;

public class harshadNumberRange {
     public static int sumFunc(int num){
        int sum=0;
        while(num>0){
        int rem=num%10;
        sum=sum+rem;
        num=num/10;
        }
        return sum;
    }

    public static boolean isHarshad(int num){
          int temp=num;
          if(temp%sumFunc(num)==0){
            return true;
          }
          return false;
    }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num value : ");
        int num=sc.nextInt();
         for(int i=1;i<=num;i++){
        if( isHarshad(i)){
            System.out.println(i);
        }
    }

    }
}
