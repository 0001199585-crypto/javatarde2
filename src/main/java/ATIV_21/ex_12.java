package ATIV_21;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ex_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> fila = new ArrayList<>(Arrays.asList(sc.nextLine().split("\\s+")));
        int k = sc.nextInt();
        if (k >= 0) {
            for (int i = 0; i < k; i++) {
                if (!fila.isEmpty()) fila.add(fila.remove(0));
            }
        }
        for (String nome : fila) System.out.println(nome);
        sc.close();
    }
}
