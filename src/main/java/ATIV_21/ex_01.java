package ATIV_21;

public class ex_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String linha = sc.nextLine();
        String[] partes = linha.split(",");
        List<String> tarefas = new ArrayList<>();
        for (String t : partes) {
            t = t.trim();
            if (!t.isEmpty()) tarefas.add(t);
        }
        for (int i = 0; i < tarefas.size(); i++) {
            System.out.println((i + 1) + ". " + tarefas.get(i));
        }
        sc.close();
    }
}

