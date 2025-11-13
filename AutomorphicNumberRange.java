import java.util.Scanner;

public class AutomorphicNumberRange {
      public static int squareOfNum(int num){
         return num*num;
    }

    public static boolean automorphicNumberFunc(int num){
        int sqr=squareOfNum(num);
        while(num>0){
            int lastdigit=num%10;
            int squarelastdigit=sqr%10;
            if(lastdigit!=squarelastdigit){
                return false;

            }
            num=num/10;
            sqr=sqr/10;
        }
        return true;

    }
     public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num value : ");
        int num=sc.nextInt();
         for(int i=0;i<=num;i++){
        if(automorphicNumberFunc(i)){
            System.out.println(i);
        }
    }

    }
}
