package MediaDeNotas;

import java.util.Arrays;
import java.util.Scanner;

public class Notas {
    private String aluno;
    private int nota[] = new int[4];
    Scanner scan = new Scanner(System.in);

    public String getAluno() {
        return aluno;
    }

    public void setAluno(String aluno) {
        this.aluno = aluno;
    }

    public int[] getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = new int[]{nota};
    }

    public void calculoNotas() {
        System.out.println("Nome do aluno:");
        aluno = scan.nextLine();
        System.out.println("Notas do aluno:");
        String[] nota = new String[4];
        String notas = null;
        int soma = 0;
        for (int i = 0; i < 4; i++) {
            System.out.print("Nota " + (i + 1) + ":");
            notas = scan.nextLine();
            nota[i] = notas;
            soma = 0;
            for (int ii = 0; ii < nota.length; ii++) {
                soma += Integer.parseInt(nota[i]);
            }

        }
        System.out.println("A média do " + aluno + " é: " + soma);
    }
}
