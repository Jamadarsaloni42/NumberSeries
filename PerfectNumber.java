import java.util.Scanner;
public class PerfectNumber {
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
        System.out.println("Enter num value : ");
        int num=sc.nextInt();
        boolean perfectNum=checkPerfectNumber(num);
        System.out.println(perfectNum);

    }
    
    
}
