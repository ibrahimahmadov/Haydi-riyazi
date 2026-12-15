import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String davam = "b";

        while (davam.equalsIgnoreCase("b")) {
            System.out.print("Birinci ədədi daxil edin: ");
            double a = sc.nextDouble();

            System.out.print("İkinci ədədi daxil edin: ");
            double b = sc.nextDouble();

            System.out.print("Əməliyyatı daxil edin (+, -, *, /): ");
            char emeliyyat = sc.next().charAt(0);

            switch (emeliyyat) {
                case '+':
                    System.out.println("Nəticə: " + (a + b));
                    break;
                case '-':
                    System.out.println("Nəticə: " + (a - b));
                    break;
                case '*':
                    System.out.println("Nəticə: " + (a * b));
                    break;
                case '/':
                    if (b == 0) {
                        System.out.println("Xəta: 0-a bölmək olmaz!");
                    } else {
                        System.out.println("Nəticə: " + (a / b));
                    }
                    break;
                default:
                    System.out.println("Xəta: yanlış əməliyyat!");
            }

            System.out.print("\nYenidən hesablamaq istəyirsiniz? (b - bəli, digər - xeyr): ");
            davam = sc.next();
            System.out.println();
        }

        System.out.println("Proqram bitdi.");
        sc.close();
    }
}