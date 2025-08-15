import java.util.Scanner;

public class Circle  {
    public void calculateArea(int i , int j ) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor do raio do circulo: ");
        double raio = scanner.nextDouble();

        final double PI = 3.1416;

       
        double area = PI * Math.pow(raio, 2);

        // Exibe o resultado
        System.out.printf("A área do círculo é: %.2f%n", area);

  System.out.print("Formato geometrico ");
     
       System.out.println("   ***   ");
        System.out.println(" *     * ");
        System.out.println("*       *");
        System.out.println(" *     * ");
        System.out.println("   ***   ");
        
        
    }
}


     



