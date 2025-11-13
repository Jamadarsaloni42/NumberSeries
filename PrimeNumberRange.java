import java.util.Scanner;

public class PrimeNumberRange {
     public static boolean checkPrimeNumber(int num){
        for(int i=2;i<num;i++){
            if(num%i==0){
                return false;
            }
           
        }
         return true;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Range for num value : ");
        int num=sc.nextInt();
       for(int i=2;i<=num;i++){
        if(checkPrimeNumber(i)){
            System.out.println(i);
        }
    }

    }
}
