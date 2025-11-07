package ATIV_21;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex_07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> palavras = new ArrayList<>();
        String linha = sc.nextLine();
        for (String p : linha.split("\\s+")) palavras.add(p);
        int min = sc.nextInt();
        palavras.removeIf(p -> p.length() < min);
        for (String p : palavras) System.out.println(p);
        sc.close();
    }
}
