package ATIV_21;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex_09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> precos = new ArrayList<>();
        int op;
        do {
            op = sc.nextInt();
            if (op == 1) precos.add(sc.nextDouble());
            else if (op == 2) for (double p : precos) System.out.println(p);
            else if (op == 3) {
                double x = sc.nextDouble();
                for (double p : precos) if (p > x) System.out.println(p);
            } else if (op == 4) precos.clear();
        } while (op != 0);
        sc.close();
    }
}
