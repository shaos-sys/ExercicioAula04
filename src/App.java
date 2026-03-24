
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
    Scanner scan = new Scanner(System.in);
    
             int cargaA;
             int cargaB;
             int limiteC = 247;

                 System.out.println("A carga máxima do elevador é de " + limiteC + " kg");

                 System.out.print("Carga A (kg): ");
                 cargaA = scan.nextInt();

                 System.out.print("Carga B (kg): ");
                 cargaB = scan.nextInt();

                 int soma = cargaA + cargaB;

                     if (soma > limiteC) {
                        System.out.println("CUIDADO! Limite de peso excedido!");
                     } else if (soma == limiteC) {
                        System.out.println("CUIDADO! Limite de peso atingido!");                                                
                     } else {
                        System.out.println("AUTORIZADO. Soma das cargas é de " + soma + " kg");

                     scan.close();
  }
 }
}
     
    


