package Calculadora;

import java.util.Scanner;

public class Calculadora {
    private int numer1;
    private int numer2;

    Scanner scan = new Scanner(System.in);

    public int getNumer1() {
        return numer1;
    }

    public void setNumer1(int numer1) {
        this.numer1 = numer1;
    }

    public int getNumer2() {
        return numer2;
    }

    public void setNumer2(int numer2) {
        this.numer2 = numer2;
    }
    public void cabecario(){
        System.out.println("""
                Calculadora
                -----------
                1- Adição.
                2- Subtração.
                3- Multiplicação.
                4- Divisão.
                5- Sair
                """);
    }
    public void adicao(){
        System.out.println("Você escolheu adição");
        System.out.println("Primeiro número:");
        numer1 = scan.nextInt();
        System.out.println("Segundo número:");
        numer2 = scan.nextInt();
        System.out.println("O resultado é: " + (numer1 + numer2));
    }
    public void subtracao(){
        System.out.println("Você escolheu subtração");
        System.out.println("Primeiro número:");
        numer1 = scan.nextInt();
        System.out.println("Segundo número:");
        numer2 = scan.nextInt();
        System.out.println("O resultado é: " + (numer1 - numer2));
    }
    public void multiplicacao(){
        System.out.println("Você escolheu multiplicação");
        System.out.println("Primeiro número:");
        numer1 = scan.nextInt();
        System.out.println("Segundo número:");
        numer2 = scan.nextInt();
        System.out.println("O resultado é: " + (numer1 * numer2));
    }
    public void divisao(){
        System.out.println("Você escolheu divisão");
        System.out.println("Primeiro número:");
        numer1 = scan.nextInt();
        System.out.println("Segundo número:");
        numer2 = scan.nextInt();
        System.out.println("O resultado é: " + (numer1 / numer2));
    }
}
