package ATIV_21;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> temps = new ArrayList<>();
        for (int i = 0; i < 7; i++) temps.add(sc.nextDouble());
        for (double t : temps) {
            System.out.print(t);
            if (t >= 35) System.out.print(" Alerta de calor");
            System.out.println();
        }
        sc.close();
    }
}
