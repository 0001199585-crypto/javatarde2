package ATIV_21;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ex_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texto = sc.nextLine();
        String[] palavras = texto.split("\\s+");
        List<String> lista = new ArrayList<>(Arrays.asList(palavras));
        for (String p : lista) if (p.length() <= 4) System.out.println(p);
        sc.close();
    }
}
