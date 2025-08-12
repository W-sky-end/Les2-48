import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number a : ");
        int a = sc.nextInt();
        System.out.println("The number A is : " + a);
        System.out.println("Enter number b : ");
        int b = sc.nextInt();
        System.out.println("The number B is : " + b);


        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a % b = " + (a % b));
        System.out.println("a / b (int)= " + (a / b));
        System.out.println("a / b (double)= " + ((double) a / b));
        System.out.println("---------------------------------------");

        a = 5;
        b = 2;
        int c = 3;
        int d = 4;
        int count = 1;

        System.out.println(count++ + ")" + "a + b * c = " + (a + b * c));
        System.out.println(count++ + ")" + "(a + b) * c = " + (a + b) * c);
        System.out.println(count++ + ")" + " a + b / c = " + (a + b / c) +
                count++ + ")" + " a + (b / c) = " + (a + (b / c)) +
                count++ + ")" + " a + (b / (double)c) = " + (a + (b / (double) c)));
        System.out.println(count++ + ")" + "a + b /c = " + (a + b / c));
        System.out.println(count++ + ")" + (++a + b));// тут сразу единица добавится до операции
        System.out.println(count++ + ")" + (b + a++) + "\nCheck : " + a);// тут мы прибавим единицу после операции
        System.out.println(count++ + ")" + "d += a * b - c = " + (d += a * b - c));
        System.out.println("New a = " + a + "\nNew d = " + d);
        System.out.println("---------------------------------------");

        System.out.println("Enter radius : ");
        double r = sc.nextDouble();
        System.out.println("The radius is : " + r);
        double l = 2 * Math.PI * r;
        double s = Math.PI * r * r;
        System.out.printf("The length is : %.3f%nThe area is : %.3f%n", l, s);
        System.out.println("---------------------------------------");

        System.out.println("Enter weight and height (Exe : 185,75.5) ");
        String line = sc.nextLine();
        String[] words = line.split(",");
        String hStr = words[0].trim();
        String wStr = words[1].trim();

        double w = Double.parseDouble(wStr);
        int h = Integer.parseInt(hStr);

        double bmi = w / Math.pow(h / 100.0, 2);

        System.out.printf("height=%d, weight=%.2f, BMI=%.2f%n", h, w, bmi);
        sc.nextLine();

        System.out.println("Enter your full name : ");
        line = sc.nextLine();
        sc.close();
        System.out.println("Length is : " + line.length());
        System.out.println("First char : " + line.charAt(0));
        System.out.println("Upper case : " + line.toUpperCase());
    }
}
