package ATIV_21;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> nomes = new ArrayList<>();
        String nome;
        while (true) {
            nome = sc.nextLine();
            if (nome.equalsIgnoreCase("FIM")) break;
            String n = nome.trim().toLowerCase();
            boolean existe = false;
            for (String s : nomes) if (s.equalsIgnoreCase(n)) existe = true;
            if (!existe) nomes.add(nome.trim());
        }
        for (String s : nomes) System.out.println(s);
        sc.close();
    }
}

