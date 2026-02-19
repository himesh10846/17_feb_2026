import java.util.Scanner;

public class Sumofdigit {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a number");
        int num= sc.nextInt();
        int n=num;
        int Sumofdigit=0;
        while (n>0){
            int i=n%10;
            Sumofdigit+=i;
            n=n/10;

            
            

                
            
        } 
            
        System.out.println("the sum of digit in number is="+Sumofdigit);
    }
}
