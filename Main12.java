import java.util.Scanner;
class Main12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(Math.abs(n % 10) % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}