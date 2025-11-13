import java.util.Scanner;
public class SpyNumber {
    public static int sumOfNumFunc(int num){
         int sum=0;
        while(num>0){
        int rem=num%10;
        sum=sum+rem;
        num=num/10;
       
        }
          return sum;
    }
     public static int mulOfNumFunc(int num){
        int mul=1;
        while(num>0){
        int rem=num%10;
        mul=mul*rem;
        num=num/10;
        }
        return mul; 
    }
    
    public static boolean spyNumFunc(int num){
        if(sumOfNumFunc(num)==mulOfNumFunc(num)){
            return true;
        }
        return false;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num value : ");
        int num=sc.nextInt();
        boolean spyNum=spyNumFunc(num);
        System.out.println(spyNum);

    }
    
}
