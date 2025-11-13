import java.util.Scanner;

public class PerfectNumberRange {
     public static int factorOfNumber(int num){
        int i=1;
        int sum=0;
           while(num>i){
            if(num%i==0){
                sum=sum+i;
            }
            i++;

           }
           return sum;
    }

    public static boolean checkPerfectNumber(int num){
           if(num==factorOfNumber(num)){
            return true;
           }
           return false;
    }
    
     public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter range for num value : ");
        int num=sc.nextInt();
       for(int i=0;i<=num;i++){
        if(checkPerfectNumber(i)){
            System.out.println(i);
        }
    }

    }
    
    
}
