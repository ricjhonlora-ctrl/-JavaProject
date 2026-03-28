import java.util.Scanner;
public class Main {
public static void main(String[]args) {Scanner input = new Scanner (System.in);
    System.out.print("Enter three numbers:");
    int a = input.nextInt();
    int b = input.nextInt();
    int c = input.nextInt();

    if (a == b && b ==c) {
        System.out.println("All numbers are equal");
    } else {
        int largest = a;
        if (b > largest) {;largest = b;

        }
        if (c > largest) {
            largest = c;
        }
        System.out.println("The largest number is" + largest);
    }
    input.close();













    
}

}










































































