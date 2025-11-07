package ATIV_21;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex_06 {
    static class Contato {
        String nome;
        String telefone;
        Contato(String nome, String telefone) {
            this.nome = nome;
            this.telefone = telefone;
        }
    }

    public class Ex6 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            List<Contato> lista = new ArrayList<>();
            String entrada;
            do {
                entrada = sc.nextLine();
                if (!entrada.equalsIgnoreCase("FIM")) {
                    String[] p = entrada.split(";");
                    lista.add(new Contato(p[0], p[1]));
                }
            } while (!entrada.equalsIgnoreCase("FIM"));
            String letra = sc.nextLine().toLowerCase();
            for (Contato c : lista)
                if (c.nome.toLowerCase().startsWith(letra))
                    System.out.println(c.nome + " - " + c.telefone);
            sc.close();
        }
    }
}
