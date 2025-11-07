package ATIV_21;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> gastos = new ArrayList<>();
        double v;
        do {
            v = sc.nextDouble();
            if (v != 0) gastos.add(v);
        } while (v != 0);
        double soma = 0;
        for (double g : gastos) {
            System.out.println(g);
            soma += g;
        }
        double media = gastos.size() > 0 ? soma / gastos.size() : 0;
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);
        sc.close();
    }
}
