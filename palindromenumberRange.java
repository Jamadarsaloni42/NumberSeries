import java.util.Scanner;

public class palindromenumberRange {
     public static int reverseNoFunc(int num){
       int rev=0;
       while(num>0){
        int rem=num%10;
        rev=rev*10+rem;
        num=num/10;
       }
       return rev;
    }

    public static boolean isPalindromeNumFunc(int num){
          return num==reverseNoFunc(num);
    }

     public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num value : ");
        int num=sc.nextInt();
         for(int i=0;i<=num;i++){
        if(isPalindromeNumFunc(i)){
            System.out.println(i);
        }
    }

    }
    
}
