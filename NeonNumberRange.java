import java.util.Scanner;

public class NeonNumberRange {
     public static boolean NeonNum(int num){
        int sum=0;
        int square=1;
        square = num*num;
        while(square>0){
            int rem = square%10;
            sum = sum+rem;
            square = square/10;
            
        }
        if(num==sum){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter num value : ");
        int num = sc.nextInt();
        for(int i=1;i<=num;i++){
        if(NeonNum(i)){
            System.out.println(i);
        }
    }
    }

}
