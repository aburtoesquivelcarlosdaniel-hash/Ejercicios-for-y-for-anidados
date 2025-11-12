import java.util.Scanner; 
 public class Potencia{
  public static void main(String [] args){ 
    Scanner sc= new Scanner(System.in); 
    int base,potencia, resultado=1; 
   System.out.println("Ingresa la base"); 
  base=sc.nextInt(); 
   System.out.println("Ingresa la potencia"); 
  potencia=sc.nextInt();
   for(int i=1;i<=potencia;i++){
  resultado *=base;
  } 
   System.out.println("La base es " + base + " elevado a " + potencia + " da como resultado: " + resultado);
   sc.close();
  }
}
     
