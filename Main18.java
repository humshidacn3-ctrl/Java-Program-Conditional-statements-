import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());

        if(n <= 9)
            System.out.println("Single Digit");
        else if(n <= 99)
            System.out.println("Two Digit");
        else if(n <= 999)
            System.out.println("Three Digit");
        else
            System.out.println("More than 3 Digits");
    }
}