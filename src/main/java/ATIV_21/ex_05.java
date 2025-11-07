package ATIV_21;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ex_05 {
    static class Produto {
        String nome;
        double preco;

        Produto(String nome, double preco) {
            this.nome = nome;
            this.preco = preco;
        }
    }

    public class Ex5 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            List<Produto> lista = new ArrayList<>();
            while (sc.hasNextLine()) {
                String linha = sc.nextLine();
                if (linha.isEmpty()) break;
                String[] p = linha.split(";");
                lista.add(new Produto(p[0], Double.parseDouble(p[1])));
            }
            for (Produto prod : lista) System.out.println(prod.nome + " - R$" + prod.preco);
            for (Produto prod : lista) if (prod.preco > 50) System.out.println(prod.nome + " - R$" + prod.preco);
            sc.close();
        }

    }
}