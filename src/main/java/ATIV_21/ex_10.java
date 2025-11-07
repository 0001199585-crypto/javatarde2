package ATIV_21;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String linha = sc.nextLine();
        String[] emails = linha.split(",");
        List<String> lista = new ArrayList<>();
        for (String e : emails) {
            String n = e.trim().toLowerCase();
            if (!lista.contains(n)) lista.add(n);
        }
        for (String e : lista) System.out.println(e);
        sc.close();
    }
}
