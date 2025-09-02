package programas;
import java.util.Scanner;
public class progrma1{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Ingrese la temperatura en grados celsius:");
        double celsius=scanner.nextDouble();
        double Fahrenheit=(9.0/5.0)*celsius+32;
        System.out.print("La temperatura en grados Fahrenheit es:"+Fahrenheit);
        scanner.close();
    }
}