import java .util.Scanner;
class Main17{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        int a=sc.nextInt();
        System.out.println("Enter b:");
        int b=sc.nextInt();
        if(a%10==b%10)
            System.out.println("Same last digit");
        else
            System.out.println("Different last digit");
    }
}