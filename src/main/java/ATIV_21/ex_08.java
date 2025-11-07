package ATIV_21;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ex_08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] codigos = sc.nextLine().split("\\s+");
        List<String> lista = new ArrayList<>(Arrays.asList(codigos));
        String alvo;
        do {
            alvo = sc.nextLine();
            if (!alvo.equalsIgnoreCase("SAIR")) {
                int cont = 0;
                for (String c : lista) if (c.equals(alvo)) cont++;
                System.out.println(cont);
            }
        } while (!alvo.equalsIgnoreCase("SAIR"));
        sc.close();
    }
}
