import java.util.Scanner;
class Main10{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int a = sc.nextInt(), b = sc.nextInt();

        if((a + b) % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}