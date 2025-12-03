package StringInversao;

import java.util.Scanner;

public class StringInversao {
    private String palavra;
    
    Scanner scan = new Scanner(System.in);

    public String getPalavra() {
        return palavra;
    }

    public void setPalavra(String palavra) {
        this.palavra = palavra;
    }
    public String inverter(){
        System.out.println("Digite a palavra para inverter:");
        palavra = scan.nextLine();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = palavra.length() -1; i>=0; i--) {
            System.out.println(stringBuilder.append(palavra.charAt(i)));
        }
        return stringBuilder.toString();
    }
}
