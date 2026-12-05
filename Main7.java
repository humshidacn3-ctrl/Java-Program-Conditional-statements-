import java.util.Scanner;
class Main7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 st number:");
        int a = sc.nextInt();
        System.out.println("Enter 2 nd number:");
        int b = sc.nextInt();
        System.out.println("Enter 3 rd number:");
        int c = sc.nextInt();
        if(a<b&&a<c)
            System.out.println("a is the smallest");
        else if(b<a&&b<c)
            System.out.println("b is the smallest");
        else
            System.out.println("c is the smallest");
    }
}