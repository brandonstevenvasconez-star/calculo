import java.util.Scanner;
public class CalculoRectangulo {
  public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    
    double largo, ancho, area, perimetro;;
    
    System.out.println("CALCULO DEL RECTANGULO");
    
    System.out.print("Ingrese el largo: ");
    largo = entrada.nextDouble();

    if (largo > 0 && ancho > 0) {

      area = largo * ancho;
      perimetro = 2 * (largo + ancho);

  } else { 
      System.out.println("Error: ingrese valores positivos. ");
  }
  entrada.close(); 
  }
}
