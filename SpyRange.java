import java.util.Scanner;

public class SpyRange {
     public static int sumOfNumberFunc(int num){
         int sum=0;
        while(num>0){
        int rem=num%10;
        sum=sum+rem;
        num=num/10;
       
        }
          return sum;
    }
     public static int mulOfNumberFunc(int num){
        int mul=1;
        while(num>0){
        int rem=num%10;
        mul=mul*rem;
        num=num/10;
        }
        return mul; 
    }
    
    public static boolean spyNumberFunc(int num){
        if(sumOfNumberFunc(num)==mulOfNumberFunc(num)){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num value : ");
        int num=sc.nextInt();
         for(int i=0;i<=num;i++){
        if(spyNumberFunc(i)){
            System.out.println(i);
        }
    }
    }
    
}
