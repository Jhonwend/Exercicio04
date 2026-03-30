// Nome: Jonathan Espindola
// Matricula: 1252211620392

import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Digite N: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Valor inválido. Número deve ser maior que zero.");
            } else {
                int contador = 1; 
                while (contador <= n) {
                    System.out.println(contador);
                    contador++;
                    }
                    System.out.println("Contagem concluída.");
                
        }
        scanner.close();



    }
}