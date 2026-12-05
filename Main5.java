import java.util.Scanner;
class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int a = sc.nextInt();

        if(a>=100&&a<=999)
            System.out.println("Three digit number");
        else
            System.out.println("Not a three digit number");
    }
}