import java.util.Scanner;
class Main8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(Math.abs(n % 10) % 3 == 0)
            System.out.println("Divisible");
        else
            System.out.println("Not Divisible");
    }
}