package Calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();
        int escolha = 0;
        do{
            calculadora.cabecario();
            escolha = scan.nextInt();
            switch (escolha){
                case 1:{
                    calculadora.adicao();
                    break;
                }
                case 2:{
                    calculadora.subtracao();
                    break;
                }
                case 3:{
                    calculadora.multiplicacao();
                    break;
                }
                case 4:{
                    calculadora.divisao();
                    break;
                }
                case 5:{
                    System.out.println("Finalizado");
                    break;
                }
                default:{
                    System.out.println("Essa opção não existe");
                }
            }
        }while(escolha!=5);
    }
}
