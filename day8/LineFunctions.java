package day8;

import java.util.Scanner;

class LineLength {

    int x1, x2, y1, y2;

    public LineLength(int x1, int x2, int y1, int y2) {
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
    }

    public double length() {

        return Math.sqrt(
                Math.pow((x2 - x1), 2)
              + Math.pow((y2 - y1), 2));
    }
}

public class LineFunctions {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter x1 x2 x3 x4 y1 y2 y3 y4");

        int x1 = sc.nextInt();
        int x2 = sc.nextInt();
        int x3 = sc.nextInt();
        int x4 = sc.nextInt();

        int y1 = sc.nextInt();
        int y2 = sc.nextInt();
        int y3 = sc.nextInt();
        int y4 = sc.nextInt();

        LineLength lc1 = new LineLength(x1, x2, y1, y2);
        double l1 = lc1.length();

        LineLength lc2 = new LineLength(x3, x4, y3, y4);
        double l2 = lc2.length();

        System.out.println("Length 1 = " + l1);
        System.out.println("Length 2 = " + l2);

        equality(l1, l2);
        int result = Double.compare(lc1.length(), lc2.length());

        if (result == 0) {
            System.out.println("Both Lines are Equal");
        }
        else if (result > 0) {
            System.out.println("Line1 > Line2");
        }
        else {
            System.out.println("Line1 < Line2");
        }

        sc.close();
    }

    public static void equality(double l1, double l2) {

        if (Double.compare(l1, l2) == 0) {
            System.out.println("Both Lines are Equal");
        } else {
            System.out.println("Both Lines are Not Equal");
        }
        
    }
}