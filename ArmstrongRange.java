import java.util.Scanner;

public class ArmstrongRange {
     public static int cubefunc(int num){
         
        return num*num*num;
    }
     public static int sumfunc(int num){
         int sum=0;
        while(num>0){
        int rem=num%10;
        sum=sum+cubefunc(rem);
        num=num/10;
       
        }
         
        return sum;
    }
    

    public static boolean isArmstrong(int num){
        int temp=num;
       
        if(temp==sumfunc(num)){
            return true;
         }

         return false;
    }

    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter num value");
    int num=sc.nextInt();
    for(int i=2;i<=num;i++){
        if(isArmstrong(i)){
            System.out.println(i);
        }
    }
   
    }
}
