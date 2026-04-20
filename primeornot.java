import java.util.*;
public class primeornot {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num =sc.nextInt();
        if(num==2){
            System.out.println(num+" is a prime number");
            return;
        }
        boolean isPrime=true;
        for(int i=2;i<=num-1;i++){
            if(num%i==0){
                isPrime=false;
                break;
            }
        }
        if(isPrime==true){
            System.out.println(num+" is a prime number");
        }else{
            System.out.println(num+" is not a prime number");
        }
    }
}
