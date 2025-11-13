import java.util.Scanner;
public class primenumber {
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
        System.out.println("Enter num value : ");
        int num=sc.nextInt();
        boolean primeNum=checkPrimeNumber(num);
        System.out.println(primeNum);

    }
    
    }
    

